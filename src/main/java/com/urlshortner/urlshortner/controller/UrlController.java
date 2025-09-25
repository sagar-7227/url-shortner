package com.urlshortner.urlshortner.controller;

import com.urlshortner.urlshortner.model.request.UrlRequest;
import com.urlshortner.urlshortner.model.response.UrlResponse;
import com.urlshortner.urlshortner.service.UrlService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/shorten")
@AllArgsConstructor
public class UrlController {

    private final UrlService service;

    @PostMapping
    public ResponseEntity<UrlResponse> createShortUrl(@RequestBody UrlRequest request) {
        if (request.getUrl() == null || request.getUrl().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(201).body(service.createShortUrl(request));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<UrlResponse> getOriginalUrl(@PathVariable String shortCode) {
        Optional<UrlResponse> response = service.getOriginalUrl(shortCode);
        return response.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{shortCode}")
    public ResponseEntity<UrlResponse> updateUrl(@PathVariable String shortCode, @RequestBody UrlRequest request) {
        if (request.getUrl() == null || request.getUrl().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Optional<UrlResponse> response = service.updateUrl(shortCode, request);
        return response.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{shortCode}")
    public ResponseEntity<Void> deleteUrl(@PathVariable String shortCode) {
        boolean deleted = service.deleteUrl(shortCode);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/{shortCode}/stats")
    public ResponseEntity<UrlResponse> getStats(@PathVariable String shortCode) {
        Optional<UrlResponse> response = service.getStats(shortCode);
        return response.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
