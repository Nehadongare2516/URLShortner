package com.neha.urlshortener.service;

import com.neha.urlshortener.model.ClickEvent;
import com.neha.urlshortener.model.ShortUrl;
import com.neha.urlshortener.repo.ClickEventRepository;
import com.neha.urlshortener.repo.ShortUrlRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Optional;

@Service
public class UrlShortenerService {

    private final ShortUrlRepository shortUrlRepository;
    private final ClickEventRepository clickEventRepository;

    private final SecureRandom secureRandom = new SecureRandom();

    @Value("${app.short-url.token-length:8}")
    private int tokenLength;

    public UrlShortenerService(ShortUrlRepository shortUrlRepository,
                                ClickEventRepository clickEventRepository) {
        this.shortUrlRepository = shortUrlRepository;
        this.clickEventRepository = clickEventRepository;
    }

    public ShortUrl createShortUrl(String originalUrl, String requestedToken) {
        validateUrl(originalUrl);

        String token = (requestedToken == null || requestedToken.isBlank())
                ? generateToken()
                : requestedToken.trim();

        if (shortUrlRepository.existsById(token)) {
            // If token provided and already exists, fail fast
            throw new IllegalArgumentException("Token already exists");
        }

        ShortUrl shortUrl = new ShortUrl(token, originalUrl, Instant.now(), true);
        return shortUrlRepository.save(shortUrl);
    }

    public ShortUrl getActiveShortUrlOrThrow(String token) {
        Optional<ShortUrl> url = shortUrlRepository.findById(token);
        if (url.isEmpty() || !url.get().isEnabled()) {
            throw new IllegalArgumentException("Short URL not found");
        }
        return url.get();
    }

    public URI resolveOriginalUrlAndRecordClick(String token, String ip) {
        ShortUrl shortUrl = getActiveShortUrlOrThrow(token);

        ClickEvent event = new ClickEvent(
                shortUrl,
                Instant.now(),
                ip,
                null
        );
        clickEventRepository.save(event);

        return URI.create(shortUrl.getOriginalUrl());
    }

    public long totalClicksFor(String token) {
        return clickEventRepository.countByShortUrl_Token(token);
    }

    public Instant firstClickedAt(String token) {
        return clickEventRepository.findFirstClickedAtByShortUrlToken(token);
    }

    public Instant lastClickedAt(String token) {
        return clickEventRepository.findLastClickedAtByShortUrlToken(token);
    }

    private void validateUrl(String originalUrl) {
        try {
            URI uri = URI.create(originalUrl);
            if (uri.getScheme() == null || uri.getHost() == null) {
                throw new IllegalArgumentException("Invalid URL");
            }
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Invalid URL");
        }
    }

    private String generateToken() {
        final String alphabet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder(tokenLength);
        for (int i = 0; i < tokenLength; i++) {
            sb.append(alphabet.charAt(secureRandom.nextInt(alphabet.length())));
        }
        return sb.toString();
    }
}

