package com.urlshortner.urlshortner.service.impl;

import com.urlshortner.urlshortner.model.dto.UrlMapping;
import com.urlshortner.urlshortner.model.request.UrlRequest;
import com.urlshortner.urlshortner.model.response.UrlResponse;
import com.urlshortner.urlshortner.repository.UrlMappingRepository;
import com.urlshortner.urlshortner.service.UrlService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final UrlMappingRepository repository;
    private final Random random = new Random();

    private String generateShortCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String code;
        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(chars.charAt(random.nextInt(chars.length())));
            }
            code = sb.toString();
        } while (repository.existsByShortCode(code));
        return code;
    }

    private UrlResponse mapToResponse(UrlMapping mapping) {
        return UrlResponse.builder()
                .id(mapping.getId())
                .url(mapping.getUrl())
                .shortCode(mapping.getShortCode())
                .createdAt(mapping.getCreatedAt())
                .updatedAt(mapping.getUpdatedAt())
                .accessCount(mapping.getAccessCount())
                .build();
    }

    @Override
    public UrlResponse createShortUrl(UrlRequest request) {
        UrlMapping mapping = new UrlMapping();
        mapping.setUrl(request.getUrl());
        mapping.setShortCode(generateShortCode());
        mapping.setCreatedAt(LocalDateTime.now());
        mapping.setUpdatedAt(LocalDateTime.now());
        repository.save(mapping);
        return mapToResponse(mapping);
    }

    @Override
    public Optional<UrlResponse> getOriginalUrl(String shortCode) {
        Optional<UrlMapping> mappingOpt = repository.findByShortCode(shortCode);
        mappingOpt.ifPresent(m -> {
            m.setAccessCount(m.getAccessCount() + 1);
            repository.save(m);
        });
        return mappingOpt.map(this::mapToResponse);
    }

    @Override
    public Optional<UrlResponse> updateUrl(String shortCode, UrlRequest request) {
        Optional<UrlMapping> mappingOpt = repository.findByShortCode(shortCode);
        if (mappingOpt.isPresent()) {
            UrlMapping mapping = mappingOpt.get();
            mapping.setUrl(request.getUrl());
            mapping.setUpdatedAt(LocalDateTime.now());
            repository.save(mapping);
            return Optional.of(mapToResponse(mapping));
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteUrl(String shortCode) {
        Optional<UrlMapping> mapping = repository.findByShortCode(shortCode);
        if (mapping.isPresent()) {
            repository.deleteByShortCode(shortCode);
            return true;
        }
        return false;
    }

    public Optional<UrlResponse> getStats(String shortCode) {
        return repository.findByShortCode(shortCode).map(this::mapToResponse);
    }

}
