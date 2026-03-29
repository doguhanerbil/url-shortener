package com.doguhan.urlshortener.service;

import com.doguhan.urlshortener.dto.ShortenUrlResponse;
import com.doguhan.urlshortener.dto.ShortenUrlStatsResponse;
import com.doguhan.urlshortener.entity.Url;
import com.doguhan.urlshortener.exception.ShortUrlNotFoundException;
import com.doguhan.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    @Value("${app.base-url}")
    private String baseUrl;


    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    private void validateUrlFormat(String originalUrl){
        if(!(originalUrl.startsWith("http://") || originalUrl.startsWith("https://"))) {
            throw new IllegalArgumentException("URL must start with http:// or https://");
        }
    }

    public String getOriginalUrl(String shortCode) {
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ShortUrlNotFoundException(shortCode));
        url.setClickCount(url.getClickCount() + 1);
        urlRepository.save(url);

        return url.getOriginalUrl();
    }

    public ShortenUrlResponse shortenUrl(String originalUrl){
        validateUrlFormat(originalUrl);

        Optional<Url> existingUrl = urlRepository.findByOriginalUrl(originalUrl);
        if(existingUrl.isPresent()) {
            Url url = existingUrl.get();
            return new ShortenUrlResponse(
                    url.getShortCode(),
                    baseUrl + "/" + url.getShortCode(),
                    url.getClickCount()
            );
        }
        String shortCode = UUID.randomUUID().toString().substring(0,8);

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);
        url.setCreatedAt(LocalDateTime.now());
        url.setClickCount(0);

        urlRepository.save(url);

        return new ShortenUrlResponse(shortCode, baseUrl + "/" +  shortCode, url.getClickCount());
    }

    public ShortenUrlStatsResponse getStats(String shortCode) {
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ShortUrlNotFoundException(shortCode));

        return new ShortenUrlStatsResponse(
                url.getShortCode(),
                url.getOriginalUrl(),
                url.getClickCount()
        );
    }
}
