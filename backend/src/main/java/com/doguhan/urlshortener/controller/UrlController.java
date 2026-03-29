package com.doguhan.urlshortener.controller;

import com.doguhan.urlshortener.dto.ShortenUrlRequest;
import com.doguhan.urlshortener.dto.ShortenUrlResponse;
import com.doguhan.urlshortener.dto.ShortenUrlStatsResponse;
import com.doguhan.urlshortener.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService urlService;


    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ShortenUrlResponse shortenUrl(@Valid @RequestBody ShortenUrlRequest request) {
        return urlService.shortenUrl(request.getOriginalUrl());
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {
        String originalUrl = urlService.getOriginalUrl(shortCode);

        return ResponseEntity.status(HttpStatus.FOUND)
                .header("Location", originalUrl)
                .build();
    }

    @GetMapping("/stats/{code}")
    public ShortenUrlStatsResponse getStats(@PathVariable String code) {
        return urlService.getStats(code);

    }
}
