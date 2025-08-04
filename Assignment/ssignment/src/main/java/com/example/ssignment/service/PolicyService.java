package com.example.ssignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ssignment.entity.Policy;
import com.example.ssignment.entity.PolicyHolder;
import com.example.ssignment.repository.PolicyHolderRepository;
import com.example.ssignment.repository.PolicyRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Autowired
    private PolicyHolderRepository policyHolderRepository;

    public Policy createPolicy(Policy policy, Long policyHolderId) {
        PolicyHolder holder = policyHolderRepository.findById(policyHolderId)
                .orElseThrow(() -> new EntityNotFoundException("PolicyHolder not found with id: " + policyHolderId));

        policy.setPolicyHolder(holder);

        try {
            return policyRepository.save(policy);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create policy", e);
        }
    }

    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Policy not found with id: " + id));
    }
}