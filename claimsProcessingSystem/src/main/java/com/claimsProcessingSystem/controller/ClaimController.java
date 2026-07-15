package com.claimsProcessingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.claimsProcessingSystem.entity.Claim;
import com.claimsProcessingSystem.service.ClaimService;
import com.claimsProcessingSystem.enums.ClaimStatus;

@RestController
@RequestMapping("/claims")
@CrossOrigin(origins="http://localhost:4200")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    // Customer submits a claim
    @PostMapping
    public Claim submitClaim(@RequestBody Claim claim) {
        return claimService.submitClaim(claim);
    }

    // Admin views all claims
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }

    // Customer views claim history
    @GetMapping("/customer/{customerId}")
    public List<Claim> getClaimsByCustomer(@PathVariable Long customerId) {
        return claimService.getClaimsByCustomer(customerId);
    }

    // Claims Officer views assigned claims
    @GetMapping("/officer/{officerId}")
    public List<Claim> getClaimsByOfficer(@PathVariable Long officerId) {
        return claimService.getClaimsByOfficer(officerId);
    }


    @PutMapping("/{claimId}/{status}")
    public Claim updateClaimStatus(@PathVariable Long claimId,
                               @PathVariable ClaimStatus status) {

    	return claimService.updateClaimStatus(claimId, status);
    }
}