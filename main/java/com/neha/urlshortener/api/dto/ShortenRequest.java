package com.neha.urlshortener.api.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class ShortenRequest {

    @NotBlank
    @Size(max = 2048)
    private String originalUrl;

    // Optional custom token
    @Size(max = 32)
    private String token;

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

