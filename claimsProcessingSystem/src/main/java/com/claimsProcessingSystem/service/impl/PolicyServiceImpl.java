package com.claimsProcessingSystem.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.claimsProcessingSystem.entity.Policy;
import com.claimsProcessingSystem.exception.ResourceNotFoundException;
import com.claimsProcessingSystem.repository.PolicyRepository;
import com.claimsProcessingSystem.service.PolicyService;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public Policy addPolicy(Policy policy) {

        if(policyRepository.existsByPolicyNumber(policy.getPolicyNumber())) {
            throw new IllegalArgumentException("Policy Number already exists");
        }

        return policyRepository.save(policy);
    }

    @Override
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    @Override
    public Policy getPolicyById(Long policyId) {

        return policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

    }

    @Override
    public Policy updatePolicy(Long policyId, Policy policy) {

        Policy existingPolicy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

        existingPolicy.setPolicyNumber(policy.getPolicyNumber());
        existingPolicy.setPolicyName(policy.getPolicyName());
        existingPolicy.setCoverageAmount(policy.getCoverageAmount());
        existingPolicy.setPremium(policy.getPremium());
        existingPolicy.setStartDate(policy.getStartDate());
        existingPolicy.setEndDate(policy.getEndDate());
        existingPolicy.setDescription(policy.getDescription());

        return policyRepository.save(existingPolicy);

    }

    @Override
    public void deletePolicy(Long policyId) {

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy Not Found"));

        policyRepository.delete(policy);

    }

}
