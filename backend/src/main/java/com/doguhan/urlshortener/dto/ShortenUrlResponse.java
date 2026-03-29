package com.doguhan.urlshortener.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class ShortenUrlResponse {

    private String shortCode;
    private String shortUrl;
    private Integer clickCount;


}
