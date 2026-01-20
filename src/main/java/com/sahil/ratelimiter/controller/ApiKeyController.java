package com.sahil.ratelimiter.controller;

import com.sahil.ratelimiter.service.ApiKeyService;
import com.sahil.ratelimiter.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api-keys")
public class ApiKeyController {

    private final ApiKeyService apiKeyService;
    private final JwtUtil jwtUtil;

    public ApiKeyController(ApiKeyService apiKeyService, JwtUtil jwtUtil) {
        this.apiKeyService = apiKeyService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/generate")
    public String generate(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam(defaultValue = "FREE") String plan
    ) {
        // Remove Bearer
        String token = authHeader.replace("Bearer ", "");

        // Decode JWT → email
        String email = jwtUtil.extractEmail(token);

        // Generate API key with plan
        return apiKeyService.generateApiKey(email, plan);
    }
}
