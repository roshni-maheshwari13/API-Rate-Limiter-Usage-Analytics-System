package com.sahil.ratelimiter.service;

import com.sahil.ratelimiter.dto.AnalyticsSummaryResponse;
import com.sahil.ratelimiter.entity.UsageStats;
import com.sahil.ratelimiter.repository.UsageStatsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {

    private final UsageStatsRepository usageStatsRepository;

    public AnalyticsService(UsageStatsRepository usageStatsRepository) {
        this.usageStatsRepository = usageStatsRepository;
    }

    // called from ApiKeyFilter
    public void recordRequest(String apiKey, boolean blocked) {

        LocalDate today = LocalDate.now();

        UsageStats stats = usageStatsRepository
                .findByApiKeyAndRequestDate(apiKey, today)
                .orElseGet(() -> {
                    UsageStats us = new UsageStats();
                    us.setApiKey(apiKey);
                    us.setRequestDate(today);
                    us.setTotalRequests(0);
                    us.setBlockedRequests(0);
                    return us;
                });

        stats.setTotalRequests(stats.getTotalRequests() + 1);

        if (blocked) {
            stats.setBlockedRequests(stats.getBlockedRequests() + 1);
        }

        usageStatsRepository.save(stats);
    }

    // 🔥 SUMMARY API
    public AnalyticsSummaryResponse getSummary() {

        Long total = usageStatsRepository.sumTotalRequests();
        Long blocked = usageStatsRepository.sumBlockedRequests();

        long totalRequests = total != null ? total : 0;
        long blockedRequests = blocked != null ? blocked : 0;

        long totalApiKeys =
                usageStatsRepository.findAll()
                        .stream()
                        .map(UsageStats::getApiKey)
                        .distinct()
                        .count();

        return new AnalyticsSummaryResponse(
                totalRequests,
                blockedRequests,
                totalApiKeys
        );
    }

    // 🔥 API KEY specific analytics
    public List<UsageStats> getByApiKey(String apiKey) {
        return usageStatsRepository.findByApiKey(apiKey);
    }

    // 🔥 all daily stats
    public List<UsageStats> getDailyStats() {
        return usageStatsRepository.findAll();
    }

    // 🔥 last 7 days analytics
    public List<UsageStats> last7Days() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);
        return usageStatsRepository.findByRequestDateBetween(start, end);
    }
}
