package com.urlshortner.urlshortner.service;

import com.urlshortner.urlshortner.model.request.UrlRequest;
import com.urlshortner.urlshortner.model.response.UrlResponse;

import java.util.Optional;

public interface UrlService {
    UrlResponse createShortUrl(UrlRequest request);
    Optional<UrlResponse> getOriginalUrl(String shortCode);
    Optional<UrlResponse> updateUrl(String shortCode, UrlRequest request);
    boolean deleteUrl(String shortCode);
    Optional<UrlResponse> getStats(String shortCode);
}
