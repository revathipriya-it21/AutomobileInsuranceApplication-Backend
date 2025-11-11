package com.hexa.Automobile.Insurance.repository;

import com.hexa.Automobile.Insurance.entity.Payment;
import com.hexa.Automobile.Insurance.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByPolicy(Policy policy);

    List<Payment> findByPolicyCustomerEmail(String email);
}
