package com.hexa.Automobile.Insurance.service;

import com.hexa.Automobile.Insurance.entity.Policy;
import com.hexa.Automobile.Insurance.entity.Proposal;
import com.hexa.Automobile.Insurance.entity.User;
import com.hexa.Automobile.Insurance.repository.PolicyRepository;
import com.hexa.Automobile.Insurance.repository.ProposalRepository;
import com.hexa.Automobile.Insurance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProposalService {

    private final ProposalRepository proposalRepository;
    private final UserRepository userRepository;
    private final PolicyRepository policyRepository;

    //  Customer creates proposal
    public Proposal createProposal(String email, String vehicleDetails) {
        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Proposal proposal = Proposal.builder()
                .customer(customer)
                .vehicleDetails(vehicleDetails)
                .status(Proposal.Status.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        return proposalRepository.save(proposal);
    }

    // Customer views own proposals
    public List<Proposal> getProposalsByCustomer(String email) {
        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return proposalRepository.findByCustomer(customer);
    }

    //  Officer/Admin approves or rejects (creates policy if approved)
    public Proposal updateProposalStatus(Long proposalId, Proposal.Status status) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new RuntimeException("Proposal not found"));

        proposal.setStatus(status);
        proposalRepository.save(proposal);

        if (status == Proposal.Status.APPROVED) {
            Policy policy = Policy.builder()
                    .policyNumber("POL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                    .customer(proposal.getCustomer())
                    .proposal(proposal)
                    .startDate(LocalDateTime.now())
                    .endDate(LocalDateTime.now().plusYears(1))
                    .build();
            policyRepository.save(policy);
        }

        return proposal;
    }

    // Officer/Admin view all proposals
    public List<Proposal> getAllProposals() {
        return proposalRepository.findAll();
    }
    public List<Policy> getPoliciesByCustomer(String email) {
        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return policyRepository.findAll()
                .stream()
                .filter(p -> p.getCustomer().getId().equals(customer.getId()))
                .toList();
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }
}
