package com.sahil.ratelimiter.service;

import com.sahil.ratelimiter.entity.enums.Plan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterService {

    private final StringRedisTemplate redisTemplate;

    @Value("${rate-limit.free.limit}")
    private int freeLimit;

    @Value("${rate-limit.pro.limit}")
    private int proLimit;

    @Value("${rate-limit.free.window}")
    private int windowSeconds;

    public RateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isRequestAllowed(String apiKey, String planName) {

        String redisKey = "rate_limit:" + apiKey;

        Long count = redisTemplate.opsForValue().increment(redisKey);

        // First request → start time window
        if (count != null && count == 1) {
            redisTemplate.expire(redisKey, Duration.ofSeconds(windowSeconds));
        }

        Plan plan;
        try {
            plan = Plan.valueOf(planName.toUpperCase());
        } catch (Exception ex) {
            plan = Plan.FREE; // fallback safety
        }

        int limit = (plan == Plan.PRO) ? proLimit : freeLimit;

        return count != null && count <= limit;
    }
}
