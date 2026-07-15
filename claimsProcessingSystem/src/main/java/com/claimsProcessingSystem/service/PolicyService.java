
package com.claimsProcessingSystem.service;

import java.util.List;

import com.claimsProcessingSystem.entity.Policy;

public interface PolicyService {

    Policy addPolicy(Policy policy);

    List<Policy> getAllPolicies();

    Policy getPolicyById(Long policyId);

    Policy updatePolicy(Long policyId, Policy policy);

    void deletePolicy(Long policyId);

}