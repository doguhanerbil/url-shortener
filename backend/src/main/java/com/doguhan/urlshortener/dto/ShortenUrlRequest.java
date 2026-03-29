package com.doguhan.urlshortener.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShortenUrlRequest {

    @NotBlank(message="Original URL cannot be null")
    private String originalUrl;
}
