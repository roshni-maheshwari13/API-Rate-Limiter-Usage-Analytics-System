package com.sahil.ratelimiter.filter;

import com.sahil.ratelimiter.entity.ApiKey;
import com.sahil.ratelimiter.entity.enums.Status;
import com.sahil.ratelimiter.exception.RateLimitExceededException;
import com.sahil.ratelimiter.repository.ApiKeyRepository;
import com.sahil.ratelimiter.service.AnalyticsService;
import com.sahil.ratelimiter.service.RateLimiterService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    private final ApiKeyRepository apiKeyRepository;
    private final RateLimiterService rateLimiterService;
    private final AnalyticsService analyticsService;

    public ApiKeyFilter(ApiKeyRepository apiKeyRepository,
                        RateLimiterService rateLimiterService,
                        AnalyticsService analyticsService) {
        this.apiKeyRepository = apiKeyRepository;
        this.rateLimiterService = rateLimiterService;
        this.analyticsService = analyticsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String requestUri = request.getRequestURI();

        // Auth & API-key-generation APIs don't need API key
        if (requestUri.startsWith("/auth")
                || requestUri.equals("/api-keys/generate")) {
            filterChain.doFilter(request, response);
            return;
        }

        String apiKeyValue = request.getHeader("X-API-KEY");

        if (apiKeyValue == null || apiKeyValue.isBlank()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("API key missing");
            return;
        }

        ApiKey apiKey = apiKeyRepository.findByApiKey(apiKeyValue).orElse(null);

        if (apiKey == null || apiKey.getStatus() == Status.BLOCKED) {
            analyticsService.recordRequest(apiKeyValue, true);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or blocked API key");
            return;
        }

        boolean allowed = rateLimiterService.isRequestAllowed(
                apiKeyValue,
                apiKey.getPlan().name()
        );

//        if (!allowed) {
//            analyticsService.recordRequest(apiKeyValue, true);
//            throw new RateLimitExceededException(
//                    "Rate limit exceeded for " + apiKey.getPlan() + " plan"
//            );
//        }
        if (!allowed) {

            analyticsService.recordRequest(apiKeyValue, true);

            response.setStatus(429); // Too Many Requests
            response.setContentType("application/json");

            response.getWriter().write("""
        {
          "error": "Rate limit exceeded",
          "plan": "%s",
          "message": "Upgrade to PRO for higher limits"
        }
        """.formatted(apiKey.getPlan()));

            return; // STOP filter chain
        }

        // Allowed request
        analyticsService.recordRequest(apiKeyValue, false);
        filterChain.doFilter(request, response);
    }
}
