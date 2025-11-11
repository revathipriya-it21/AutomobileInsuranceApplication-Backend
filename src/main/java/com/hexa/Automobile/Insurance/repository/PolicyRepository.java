package com.hexa.Automobile.Insurance.repository;

import com.hexa.Automobile.Insurance.entity.Policy;
import com.hexa.Automobile.Insurance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
    List<Policy> findByCustomer(User customer);
}
