package com.sahil.ratelimiter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiKeyResponseDto {

    private String apiKey;
    private String plan;
    private String status;
}
