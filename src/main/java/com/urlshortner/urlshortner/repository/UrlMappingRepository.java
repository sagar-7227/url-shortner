package com.urlshortner.urlshortner.repository;

import com.urlshortner.urlshortner.model.dto.UrlMapping;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {

    Optional<UrlMapping> findByShortCode(String shortCode);

    @Transactional
    void deleteByShortCode(String shortCode);

    boolean existsByShortCode(String shortCode);

}
