package com.claimsProcessingSystem.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.claimsProcessingSystem.entity.Claim;
import com.claimsProcessingSystem.entity.User;
import com.claimsProcessingSystem.enums.ClaimStatus;
import com.claimsProcessingSystem.exception.ResourceNotFoundException;
import com.claimsProcessingSystem.repository.ClaimRepository;
import com.claimsProcessingSystem.repository.UserRepository;

import com.claimsProcessingSystem.service.ClaimService;

@Service
public class ClaimServiceImpl implements ClaimService {

    @Autowired
    private ClaimRepository claimRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public Claim submitClaim(Claim claim) {

        claim.setStatus(ClaimStatus.PENDING);

        return claimRepository.save(claim);
    }

    @Override
    public List<Claim> getAllClaims() {

        return claimRepository.findAll();
    }

    @Override
    public List<Claim> getClaimsByCustomer(Long customerId) {

        return claimRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Claim> getClaimsByOfficer(Long officerId) {

        return claimRepository.findByClaimsOfficerId(officerId);
    }

    @Override
    public Claim getClaimById(Long id) {

        return claimRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Claim Not Found"));
    }

    
    @Override
    public Claim assignClaimsOfficer(Long claimId, Long officerId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        User officer = userRepository.findById(officerId)
                .orElseThrow(() -> new ResourceNotFoundException("Claims Officer Not Found"));

        claim.setClaimsOfficer(officer);

        return claimRepository.save(claim);
    }


    @Override
    public Claim updateClaimStatus(Long claimId, ClaimStatus status) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        claim.setStatus(status);

        return claimRepository.save(claim);
    }
    
    @Override
    public Claim createClaim(Claim claim) {
        return claimRepository.save(claim);
    }

    @Override
    public Claim updateClaim(Long id, Claim claim) {

        Claim existingClaim = claimRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        existingClaim.setClaimAmount(claim.getClaimAmount());
        existingClaim.setClaimDate(claim.getClaimDate());
        existingClaim.setClaimReason(claim.getClaimReason());
        existingClaim.setStatus(claim.getStatus());

        return claimRepository.save(existingClaim);
    }

    @Override
    public void deleteClaim(Long id) {

        Claim claim = claimRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Claim Not Found"));

        claimRepository.delete(claim);
    }
    
}