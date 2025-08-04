package com.example.ssignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ssignment.entity.PolicyHolder;
import com.example.ssignment.repository.PolicyHolderRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PolicyHolderService {
    @Autowired
    private PolicyHolderRepository repo;

    public PolicyHolder create(PolicyHolder p) {
        try {
            return repo.save(p);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create PolicyHolder", e);
        }
    }

    public PolicyHolder get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("PolicyHolder not found with id: " + id));
    }
}
