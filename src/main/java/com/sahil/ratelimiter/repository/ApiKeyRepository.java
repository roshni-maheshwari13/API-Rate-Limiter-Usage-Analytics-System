package com.sahil.ratelimiter.repository;

import com.sahil.ratelimiter.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApiKeyRepository extends JpaRepository<ApiKey, Long> {
    Optional<ApiKey> findByApiKey(String apiKey);
    long countByStatus(com.sahil.ratelimiter.entity.enums.Status status);

}
