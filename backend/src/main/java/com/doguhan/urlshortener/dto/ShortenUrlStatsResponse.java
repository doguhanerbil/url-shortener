package com.doguhan.urlshortener.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShortenUrlStatsResponse {

    private String shortCode;
    private String originalUrl;
    private Integer clickCount;

    public ShortenUrlStatsResponse(String shortCode, String originalUrl, Integer clickCount) {
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
        this.clickCount = clickCount;
    }
}
