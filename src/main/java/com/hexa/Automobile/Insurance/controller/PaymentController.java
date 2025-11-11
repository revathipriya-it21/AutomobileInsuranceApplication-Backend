package com.hexa.Automobile.Insurance.controller;

import com.hexa.Automobile.Insurance.dto.PaymentRequest;
import com.hexa.Automobile.Insurance.dto.PaymentResponse;
import com.hexa.Automobile.Insurance.entity.Payment;
import com.hexa.Automobile.Insurance.entity.Policy;
import com.hexa.Automobile.Insurance.repository.PolicyRepository;
import com.hexa.Automobile.Insurance.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final PolicyRepository policyRepository;

    //  Customer makes a payment
    @PostMapping("/create")
    public ResponseEntity<PaymentResponse> makePayment(@RequestBody PaymentRequest request) {
        Payment payment = paymentService.makePayment(request.getPolicyId(), request.getAmount());
        return ResponseEntity.ok(convertToResponse(payment));
    }
    // User views their own payments using JWT token
    @GetMapping("/my")
    public ResponseEntity<List<PaymentResponse>> getMyPayments(org.springframework.security.core.Authentication authentication) {
        String email = authentication.getName();

        List<PaymentResponse> responses = paymentService.getPaymentsByCustomerEmail(email)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }


    // Officer/Admin updates payment status
    @PutMapping("/{id}/status")
    public ResponseEntity<PaymentResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody PaymentRequest request) {

        Payment payment = paymentService.updatePaymentStatus(id, Payment.Status.valueOf(request.getStatus()));
        return ResponseEntity.ok(convertToResponse(payment));
    }

    //  View payments of a policy
    @GetMapping("/policy/{policyId}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByPolicy(@PathVariable Long policyId) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        List<PaymentResponse> responses = paymentService.getPaymentsByPolicy(policy)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    //  Admin view all payments
    @GetMapping("/all")
    public ResponseEntity<List<PaymentResponse>> getAllPayments() {
        List<PaymentResponse> responses = paymentService.getAllPayments()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    private PaymentResponse convertToResponse(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getPolicy().getId(),
                payment.getAmount(),
                payment.getStatus().name(),
                payment.getPaymentDate()
        );
    }
}
