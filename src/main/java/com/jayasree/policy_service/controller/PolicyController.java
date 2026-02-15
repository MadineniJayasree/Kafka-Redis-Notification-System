package com.jayasree.policy_service.controller;

import com.jayasree.policy_service.entity.Policy;
import com.jayasree.policy_service.service.PolicyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @GetMapping("/{policyId}")
    public ResponseEntity<Policy> getPolicy(@PathVariable String policyId){
        return ResponseEntity.ok(policyService.getPolicy(policyId));
    }
    @PostMapping("/publish-test")
    public String publishTest() {
        policyService.publishTestEvent();
        return "Published";
    }

}
