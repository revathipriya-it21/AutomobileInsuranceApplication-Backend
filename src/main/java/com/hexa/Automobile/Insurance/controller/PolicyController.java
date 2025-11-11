package com.hexa.Automobile.Insurance.controller;

import com.hexa.Automobile.Insurance.dto.PolicyResponse;
import com.hexa.Automobile.Insurance.entity.Policy;
import com.hexa.Automobile.Insurance.entity.User;
import com.hexa.Automobile.Insurance.repository.PolicyRepository;
import com.hexa.Automobile.Insurance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.hexa.Automobile.Insurance.service.ProposalService;


import java.util.List;

@RestController
@RequestMapping("/api/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final ProposalService proposalService;

    // customer views own policies
    @GetMapping("/my")
    public ResponseEntity<List<PolicyResponse>> getMyPolicies(Authentication authentication) {
        String email = authentication.getName();
        List<Policy> policies = proposalService.getPoliciesByCustomer(email);

        List<PolicyResponse> responses = policies.stream()
                .map(p -> new PolicyResponse(
                        p.getId(),
                        p.getPolicyNumber(),
                        p.getStartDate().toString(),
                        p.getEndDate().toString()
                ))
                .toList();

        return ResponseEntity.ok(responses);
    }

    // Officer views all policies
    @GetMapping("/all")
    public ResponseEntity<List<PolicyResponse>> getAllPolicies() {
        List<Policy> policies = proposalService.getAllPolicies();

        List<PolicyResponse> responses = policies.stream()
                .map(p -> new PolicyResponse(
                        p.getId(),
                        p.getPolicyNumber(),
                        p.getStartDate().toString(),
                        p.getEndDate().toString()
                ))
                .toList();

        return ResponseEntity.ok(responses);
    }
}
