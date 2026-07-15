package com.claimsProcessingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.claimsProcessingSystem.entity.Claim;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByCustomerId(Long customerId);

    List<Claim> findByClaimsOfficerId(Long officerId);

}