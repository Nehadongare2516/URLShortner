package com.neha.urlshortener.api.dto;

import java.time.Instant;

public class StatsResponse {
    private String token;
    private String originalUrl;
    private long totalClicks;
    private Instant firstClickedAt;
    private Instant lastClickedAt;

    public StatsResponse() {
    }

    public StatsResponse(String token, String originalUrl, long totalClicks, Instant firstClickedAt, Instant lastClickedAt) {
        this.token = token;
        this.originalUrl = originalUrl;
        this.totalClicks = totalClicks;
        this.firstClickedAt = firstClickedAt;
        this.lastClickedAt = lastClickedAt;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public long getTotalClicks() {
        return totalClicks;
    }

    public void setTotalClicks(long totalClicks) {
        this.totalClicks = totalClicks;
    }

    public Instant getFirstClickedAt() {
        return firstClickedAt;
    }

    public void setFirstClickedAt(Instant firstClickedAt) {
        this.firstClickedAt = firstClickedAt;
    }

    public Instant getLastClickedAt() {
        return lastClickedAt;
    }

    public void setLastClickedAt(Instant lastClickedAt) {
        this.lastClickedAt = lastClickedAt;
    }
}

