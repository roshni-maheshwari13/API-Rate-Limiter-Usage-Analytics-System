package com.sahil.ratelimiter.controller;

import com.sahil.ratelimiter.dto.AnalyticsSummaryResponse;
import com.sahil.ratelimiter.entity.UsageStats;
import com.sahil.ratelimiter.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    // 🔐 JWT protected (dashboard)
    @GetMapping("/summary")
    public AnalyticsSummaryResponse summary() {
        return analyticsService.getSummary();
    }

    // 🔐 JWT protected
    @GetMapping("/by-api-key")
    public List<UsageStats> byApiKey(@RequestParam String apiKey) {
        return analyticsService.getByApiKey(apiKey);
    }

    // 🔐 JWT protected
    @GetMapping("/daily")
    public List<UsageStats> daily() {
        return analyticsService.getDailyStats();
    }

    // 🔐 JWT protected (graph)
    @GetMapping("/last-7-days")
    public List<UsageStats> last7Days() {
        return analyticsService.last7Days();
    }
}
