package com.hexa.Automobile.Insurance.service;

import com.hexa.Automobile.Insurance.entity.Claim;
import com.hexa.Automobile.Insurance.entity.Payment;
import com.hexa.Automobile.Insurance.entity.Policy;
import com.hexa.Automobile.Insurance.entity.User;
import com.hexa.Automobile.Insurance.repository.ClaimRepository;
import com.hexa.Automobile.Insurance.repository.PaymentRepository;
import com.hexa.Automobile.Insurance.repository.PolicyRepository;
import com.hexa.Automobile.Insurance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    //Customer creates a claim (only if payment SUCCESS exists)
    public Claim createClaim(Long policyId, String description) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        // Check if policy has at least one SUCCESS payment
        boolean hasSuccessPayment = paymentRepository.findByPolicy(policy).stream()
                .anyMatch(p -> p.getStatus() == Payment.Status.SUCCESS);

        if (!hasSuccessPayment) {
            throw new RuntimeException("Cannot raise claim: No successful payment found for this policy");
        }

        Claim claim = Claim.builder()
                .claimNumber("CLM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .policy(policy)
                .description(description)
                .status(Claim.Status.PENDING)
                .build();

        return claimRepository.save(claim);
    }

    // Officer approves or rejects claim
    public Claim updateClaimStatus(Long claimId, Claim.Status status) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        claim.setStatus(status);
        return claimRepository.save(claim);
    }

    public List<Claim> getClaimsByCustomer(User customer) {
        return claimRepository.findByPolicyCustomer(customer);
    }

    //Officer views all claims
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }
    public List<Claim> getClaimsByCustomerEmail(String email) {
        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return claimRepository.findByPolicyCustomer(customer);
    }
}
