package com.sahil.ratelimiter.service;

import com.sahil.ratelimiter.entity.ApiKey;
import com.sahil.ratelimiter.entity.User;
import com.sahil.ratelimiter.entity.enums.Plan;
import com.sahil.ratelimiter.entity.enums.Status;
import com.sahil.ratelimiter.repository.ApiKeyRepository;
import com.sahil.ratelimiter.repository.UserRepository;
import com.sahil.ratelimiter.util.ApiKeyGenerator;
import org.springframework.stereotype.Service;

@Service
public class ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;
    private final UserRepository userRepository;

    public ApiKeyService(ApiKeyRepository apiKeyRepository,
                         UserRepository userRepository) {
        this.apiKeyRepository = apiKeyRepository;
        this.userRepository = userRepository;
    }

    public String generateApiKey(String email, String plan) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "User must be registered before generating API key"
                        )
                );

        Plan selectedPlan;
        try {
            selectedPlan = Plan.valueOf(plan.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalStateException("Invalid plan: " + plan);
        }

        ApiKey apiKey = new ApiKey();
        apiKey.setApiKey(ApiKeyGenerator.generate());
        apiKey.setUser(user);
        apiKey.setPlan(selectedPlan);
        apiKey.setStatus(Status.ACTIVE);

        apiKeyRepository.save(apiKey);

        return apiKey.getApiKey();
    }
}
