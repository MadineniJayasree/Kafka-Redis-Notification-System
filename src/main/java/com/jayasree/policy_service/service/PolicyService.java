package com.jayasree.policy_service.service;

import com.jayasree.policy_service.entity.Policy;
import com.jayasree.policy_service.event.PolicyEvent;
import com.jayasree.policy_service.repository.PolicyRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.util.UUID;

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final RedisTemplate<String, Object> redisTemplate;
    private final KafkaTemplate<String, PolicyEvent> kafkaTemplate;

    public PolicyService(PolicyRepository policyRepository,
                         RedisTemplate<String, Object> redisTemplate,
                         KafkaTemplate<String, PolicyEvent> kafkaTemplate) {
        this.policyRepository = policyRepository;
        this.redisTemplate = redisTemplate;
        this.kafkaTemplate = kafkaTemplate;
    }
    public void publishTestEvent() {

        Policy policy = policyRepository.findById("10001")
                .orElseThrow(() ->
                        new RuntimeException("Test policy not found"));

        PolicyEvent event = new PolicyEvent(
                UUID.randomUUID().toString(),
                "POLICY_CREATED",
                policy.getPolicyId(),
                policy.getUserEmail(),
                policy.getUserPhone()
        );

        kafkaTemplate.send("policy-events", policy.getPolicyId(), event)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Test event published successfully");
                    } else {
                        System.out.println("Failed to publish test event: " + ex.getMessage());
                    }
                });
    }

    public Policy getPolicy(String policyId) {

        String cacheKey = "policy:" + policyId;

        // 1️⃣ Check Redis Cache
        Policy cachedPolicy = (Policy) redisTemplate.opsForValue().get(cacheKey);
        if (cachedPolicy != null) {
            System.out.println("Fetched from Redis");
            return cachedPolicy;
        }

        // 2️⃣ Fetch from DB
        System.out.println("Fetching from DB");

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Policy data not found"
                        )
                );

        // 3️⃣ Store in Redis with TTL
        redisTemplate.opsForValue()
                .set(cacheKey, policy, Duration.ofMinutes(10));

        // 4️⃣ Publish BULK Kafka Events
        System.out.println("Publishing 10 events to Kafka");

        for (int i = 1; i <= 10; i++) {

            PolicyEvent event = new PolicyEvent(
                    UUID.randomUUID().toString(),
                    "POLICY_VIEWED",
                    policy.getPolicyId(),
                    policy.getUserEmail(),
                    policy.getUserPhone()
            );


            kafkaTemplate
                    .send("policy-events", policy.getPolicyId(), event)
                    .whenComplete((result, ex) -> {
                        if (ex == null) {
                            System.out.println(
                                    "Sent -> Partition: "
                                            + result.getRecordMetadata().partition()
                                            + " Offset: "
                                            + result.getRecordMetadata().offset()
                            );
                        } else {
                            System.out.println(
                                    "Kafka send failed: " + ex.getMessage()
                            );
                        }
                    });
        }

        return policy;
    }
}
