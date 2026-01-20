package com.sahil.ratelimiter.dto;

import java.time.LocalDate;

public class DailyAnalyticsResponse {

    private LocalDate date;
    private long totalRequests;
    private long blockedRequests;

    public DailyAnalyticsResponse(LocalDate date, long totalRequests, long blockedRequests) {
        this.date = date;
        this.totalRequests = totalRequests;
        this.blockedRequests = blockedRequests;
    }

    public LocalDate getDate() {
        return date;
    }

    public long getTotalRequests() {
        return totalRequests;
    }

    public long getBlockedRequests() {
        return blockedRequests;
    }
}
