package com.sahil.ratelimiter.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
        name = "usage_stats",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"apiKey", "requestDate"})
        }
)
public class UsageStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String apiKey;

    @Column(nullable = false)
    private LocalDate requestDate;

    private int totalRequests;

    private int blockedRequests;

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public int getTotalRequests() {
        return totalRequests;
    }

    public void setTotalRequests(int totalRequests) {
        this.totalRequests = totalRequests;
    }

    public int getBlockedRequests() {
        return blockedRequests;
    }

    public void setBlockedRequests(int blockedRequests) {
        this.blockedRequests = blockedRequests;
    }
}
