package com.neha.urlshortener.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "click_events")
public class ClickEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "short_token", referencedColumnName = "token")
    private ShortUrl shortUrl;

    private Instant clickedAt;

    // optional tracking fields
    private String ip;
    private String userAgent;

    protected ClickEvent() {
    }

    public ClickEvent(ShortUrl shortUrl, Instant clickedAt, String ip, String userAgent) {
        this.shortUrl = shortUrl;
        this.clickedAt = clickedAt;
        this.ip = ip;
        this.userAgent = userAgent;
    }

    public Long getId() {
        return id;
    }

    public ShortUrl getShortUrl() {
        return shortUrl;
    }

    public Instant getClickedAt() {
        return clickedAt;
    }

    public String getIp() {
        return ip;
    }

    public String getUserAgent() {
        return userAgent;
    }
}

