package com.sahil.ratelimiter.repository;

import com.sahil.ratelimiter.entity.UsageStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UsageStatsRepository extends JpaRepository<UsageStats, Long> {
    Optional<UsageStats> findByApiKeyAndRequestDate(String apiKey, LocalDate requestDate);
    List<UsageStats> findByApiKey(String apiKey);
    List<UsageStats> findByRequestDateBetween(LocalDate startDate, LocalDate endDate);
    @Query("SELECT SUM(u.totalRequests) FROM UsageStats u")
    Long sumTotalRequests();

    @Query("SELECT SUM(u.blockedRequests) FROM UsageStats u")
    Long sumBlockedRequests();

}
