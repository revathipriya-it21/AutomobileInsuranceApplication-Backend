package com.hexa.Automobile.Insurance.controller;

import com.hexa.Automobile.Insurance.dto.ProposalRequest;
import com.hexa.Automobile.Insurance.dto.ProposalResponse;
import com.hexa.Automobile.Insurance.dto.ProposalStatusRequest;
import com.hexa.Automobile.Insurance.entity.Proposal;
import com.hexa.Automobile.Insurance.service.ProposalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@RestController
@RequestMapping("/api/proposals")
@RequiredArgsConstructor
public class ProposalController {

    private final ProposalService proposalService;

    //Customer creates proposal
    @PostMapping("/create")
    public ResponseEntity<ProposalResponse> createProposal(
            Authentication authentication,
            @RequestBody ProposalRequest request) {

        String email = authentication.getName();
        Proposal proposal = proposalService.createProposal(email, request.getVehicleDetails());

        ProposalResponse response = new ProposalResponse(
                proposal.getId(),
                proposal.getVehicleDetails(),
                proposal.getStatus().name(),
                proposal.getCreatedAt().toString()
        );

        return ResponseEntity.ok(response);
    }

    //Customer views own proposals
    @GetMapping("/my")
    public ResponseEntity<List<Proposal>> myProposals(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(proposalService.getProposalsByCustomer(email));
    }

    //Officer approves or rejects proposal
    @PutMapping("/{id}/status")
    public ResponseEntity<ProposalResponse> updateProposalStatus(
            @PathVariable Long id,
            @RequestBody ProposalStatusRequest request) {

        Proposal proposal = proposalService.updateProposalStatus(id, request.getStatus());

        ProposalResponse response = new ProposalResponse(
                proposal.getId(),
                proposal.getVehicleDetails(),
                proposal.getStatus().name(),
                proposal.getCreatedAt().toString()
        );

        return ResponseEntity.ok(response);
    }


    // Officer view all proposals
    @GetMapping("/all")
    public ResponseEntity<List<Proposal>> getAllProposals() {
        return ResponseEntity.ok(proposalService.getAllProposals());
    }
}
