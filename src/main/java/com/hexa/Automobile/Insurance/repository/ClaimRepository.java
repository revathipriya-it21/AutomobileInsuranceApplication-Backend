package com.hexa.Automobile.Insurance.repository;

import com.hexa.Automobile.Insurance.entity.Claim;
import com.hexa.Automobile.Insurance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
        List<Claim> findByPolicyCustomer(User customer);

    }


