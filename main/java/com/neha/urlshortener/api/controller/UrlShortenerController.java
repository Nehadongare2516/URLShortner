package com.neha.urlshortener.api.controller;

import com.neha.urlshortener.api.dto.ShortenRequest;
import com.neha.urlshortener.api.dto.ShortUrlResponse;
import com.neha.urlshortener.api.dto.StatsResponse;
import com.neha.urlshortener.model.ShortUrl;
import com.neha.urlshortener.service.UrlShortenerService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@RestController
@RequestMapping
public class UrlShortenerController {

    private final UrlShortenerService urlShortenerService;

    public UrlShortenerController(UrlShortenerService urlShortenerService) {
        this.urlShortenerService = urlShortenerService;
    }

    @PostMapping("/api/shorten")
    public ResponseEntity<ShortUrlResponse> shorten(@Valid @RequestBody ShortenRequest request) {
        ShortUrl created = urlShortenerService.createShortUrl(request.getOriginalUrl(), request.getToken());

        String shortUrl = "/" + created.getToken();
        ShortUrlResponse response = new ShortUrlResponse(created.getToken(), shortUrl, created.getOriginalUrl(), created.getCreatedAt());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{token}")
    public ResponseEntity<Void> redirect(@PathVariable String token, HttpServletRequest request) {
        String ip = request.getRemoteAddr();

        java.net.URI original = urlShortenerService.resolveOriginalUrlAndRecordClick(token, ip);

        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, original.toString())
                .build();
    }

    @GetMapping("/api/stats/{token}")
    public StatsResponse stats(@PathVariable String token) {
        ShortUrl url = urlShortenerService.getActiveShortUrlOrThrow(token);

        return new StatsResponse(
                token,
                url.getOriginalUrl(),
                urlShortenerService.totalClicksFor(token),
                urlShortenerService.firstClickedAt(token),
                urlShortenerService.lastClickedAt(token)
        );
    }
}

