package com.jayasree.policy_service.config;

import com.jayasree.policy_service.entity.Policy;
import com.jayasree.policy_service.event.PolicyEvent;
import com.jayasree.policy_service.repository.PolicyRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader {

    private final PolicyRepository repository;

    public DataLoader(PolicyRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void load() {

        if (repository.existsById("10001")) {
            return;
        }

        Policy policy = new Policy();
        policy.setPolicyId("10001");
        policy.setPolicyType("InForce");
        policy.setPolicyHolder("Jayasree");
        policy.setExpiryDate(LocalDate.of(2030, 12, 31));
        policy.setStatus("ACTIVE");

        policy.setUserEmail("jayasreemadineni20@gmail.com");
        policy.setUserPhone("9391713719");

        repository.save(policy);

        System.out.println("Test policy inserted into DB");
    }
}
