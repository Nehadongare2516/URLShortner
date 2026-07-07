package com.neha.urlshortener.api.dto;

import java.time.Instant;

public class ShortUrlResponse {
    private String token;
    private String shortUrl;
    private String originalUrl;
    private Instant createdAt;

    public ShortUrlResponse() {
    }

    public ShortUrlResponse(String token, String shortUrl, String originalUrl, Instant createdAt) {
        this.token = token;
        this.shortUrl = shortUrl;
        this.originalUrl = originalUrl;
        this.createdAt = createdAt;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}

