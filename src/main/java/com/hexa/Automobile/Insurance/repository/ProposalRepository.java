package com.hexa.Automobile.Insurance.repository;

import com.hexa.Automobile.Insurance.entity.Proposal;
import com.hexa.Automobile.Insurance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProposalRepository extends JpaRepository<Proposal, Long> {

    List<Proposal> findByCustomer(User customer);
}
