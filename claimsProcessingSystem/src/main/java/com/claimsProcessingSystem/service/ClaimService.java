
package com.claimsProcessingSystem.service;

import java.util.List;

import com.claimsProcessingSystem.entity.Claim;
import com.claimsProcessingSystem.enums.ClaimStatus;

public interface ClaimService {
	

    Claim submitClaim(Claim claim);

    List<Claim> getAllClaims();

    List<Claim> getClaimsByCustomer(Long customerId);

    List<Claim> getClaimsByOfficer(Long officerId);

    Claim getClaimById(Long id);

    Claim updateClaimStatus(Long claimId, ClaimStatus status);
    
    Claim createClaim(Claim claim);
    
    Claim updateClaim(Long id, Claim claim);
    
    void deleteClaim(Long id);
    
    Claim assignClaimsOfficer(Long claimid, Long officerId);
    

}