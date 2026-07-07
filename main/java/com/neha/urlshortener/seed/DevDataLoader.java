package com.neha.urlshortener.seed;

import com.neha.urlshortener.model.ShortUrl;
import com.neha.urlshortener.repo.ShortUrlRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class DevDataLoader implements CommandLineRunner {

    private final ShortUrlRepository shortUrlRepository;

    public DevDataLoader(ShortUrlRepository shortUrlRepository) {
        this.shortUrlRepository = shortUrlRepository;
    }

    @Override
    public void run(String... args) {
        if (shortUrlRepository.count() > 0) {
            return;
        }

        shortUrlRepository.save(new ShortUrl("google8", "https://www.google.com", Instant.now(), true));
        shortUrlRepository.save(new ShortUrl("spring11", "https://spring.io", Instant.now(), true));
    }
}

