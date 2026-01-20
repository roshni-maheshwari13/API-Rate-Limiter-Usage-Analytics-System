package com.sahil.ratelimiter.dto;

public class AnalyticsSummaryResponse {

    private long totalRequests;
    private long blockedRequests;
    private long totalApiKeys;

    public AnalyticsSummaryResponse(long totalRequests,
                                    long blockedRequests,
                                    long totalApiKeys) {
        this.totalRequests = totalRequests;
        this.blockedRequests = blockedRequests;
        this.totalApiKeys = totalApiKeys;
    }

    public long getTotalRequests() {
        return totalRequests;
    }

    public long getBlockedRequests() {
        return blockedRequests;
    }

    public long getTotalApiKeys() {
        return totalApiKeys;
    }
}
