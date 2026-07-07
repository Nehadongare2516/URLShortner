package com.neha.urlshortener.repo;

import com.neha.urlshortener.model.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {

    long countByShortUrl_Token(String token);

    @Query("select min(c.clickedAt) from ClickEvent c where c.shortUrl.token = :token")
    Instant findFirstClickedAtByShortUrlToken(String token);

    @Query("select max(c.clickedAt) from ClickEvent c where c.shortUrl.token = :token")
    Instant findLastClickedAtByShortUrlToken(String token);
}


