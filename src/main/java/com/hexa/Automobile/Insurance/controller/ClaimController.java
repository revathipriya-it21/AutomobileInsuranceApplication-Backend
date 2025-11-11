package com.hexa.Automobile.Insurance.controller;

import com.hexa.Automobile.Insurance.dto.ClaimRequest;
import com.hexa.Automobile.Insurance.dto.ClaimResponse;
import com.hexa.Automobile.Insurance.entity.Claim;
import com.hexa.Automobile.Insurance.entity.User;
import com.hexa.Automobile.Insurance.repository.UserRepository;
import com.hexa.Automobile.Insurance.service.ClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    //Customer creates a claim
    @PostMapping("/create/{policyId}")
    public ResponseEntity<ClaimResponse> createClaim(
            @PathVariable Long policyId,
            @RequestBody ClaimRequest request) {

        Claim claim = claimService.createClaim(policyId, request.getDescription());
        return ResponseEntity.ok(convertToResponse(claim));
    }

    // Officer approves or rejects claim
    @PutMapping("/{id}/status")
    public ResponseEntity<ClaimResponse> updateClaimStatus(
            @PathVariable Long id,
            @RequestBody ClaimRequest request) {

        Claim claim = claimService.updateClaimStatus(id, Claim.Status.valueOf(request.getStatus()));
        return ResponseEntity.ok(convertToResponse(claim));
    }

    // Customer can view their own claims
    @GetMapping("/my")
    public ResponseEntity<List<ClaimResponse>> myClaims(Authentication authentication) {
        String email = authentication.getName();
        List<Claim> claims = claimService.getClaimsByCustomerEmail(email);

        return ResponseEntity.ok(
                claims.stream().map(this::convertToResponse).toList()
        );
    }

    // Officer views all claims
    @GetMapping("/all")
    public ResponseEntity<List<ClaimResponse>> getAllClaims() {
        List<Claim> claims = claimService.getAllClaims();
        return ResponseEntity.ok(
                claims.stream().map(this::convertToResponse).toList()
        );
    }

    // Mapper (entity -> DTO)
    private ClaimResponse convertToResponse(Claim claim) {
        return new ClaimResponse(
                claim.getId(),
                claim.getClaimNumber(),
                claim.getPolicy().getId(),
                claim.getDescription(),
                claim.getStatus().name(),
                claim.getCreatedAt()
        );
    }
}
