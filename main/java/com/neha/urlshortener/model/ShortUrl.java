package com.neha.urlshortener.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "short_urls")
public class ShortUrl {

    @Id
    private String token;

    @Column(nullable = false, length = 2048)
    private String originalUrl;

    @Column(nullable = false)
    private Instant createdAt;

    private boolean enabled = true;

    protected ShortUrl() {
    }

    public ShortUrl(String token, String originalUrl, Instant createdAt, boolean enabled) {
        this.token = token;
        this.originalUrl = originalUrl;
        this.createdAt = createdAt;
        this.enabled = enabled;
    }

    public String getToken() {
        return token;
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

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}

