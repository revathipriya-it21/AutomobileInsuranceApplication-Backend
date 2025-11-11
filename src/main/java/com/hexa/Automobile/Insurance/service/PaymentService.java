package com.hexa.Automobile.Insurance.service;

import com.hexa.Automobile.Insurance.entity.Payment;
import com.hexa.Automobile.Insurance.entity.Policy;
import com.hexa.Automobile.Insurance.repository.PaymentRepository;
import com.hexa.Automobile.Insurance.repository.PolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PolicyRepository policyRepository;

    //Customer makes payment
    public Payment makePayment(Long policyId, Double amount) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        Payment payment = Payment.builder()
                .policy(policy)
                .amount(amount)
                .status(Payment.Status.SUCCESS)
                .build();

        return paymentRepository.save(payment);
    }

    //Officer updates payment status
    public Payment updatePaymentStatus(Long paymentId, Payment.Status status) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(status);
        return paymentRepository.save(payment);
    }

    //Get payments by policy
    public List<Payment> getPaymentsByPolicy(Policy policy) {
        return paymentRepository.findByPolicy(policy);
    }

    //Get all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    //Get all payments made by user
    public List<Payment> getPaymentsByCustomerEmail(String email) {
        return paymentRepository.findByPolicyCustomerEmail(email);
    }
}

