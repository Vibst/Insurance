package com.example.ssignment.service;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.ssignment.entity.Claim;
import com.example.ssignment.repository.ClaimRepository;
import com.example.ssignment.repository.PolicyRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class ClaimService {
    @Autowired
    private ClaimRepository repo;
    @Autowired
    private PolicyRepository policyRepo;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public Claim create(Claim claim, Long policyId) {
        try {
            com.example.ssignment.entity.Policy policy = policyRepo.findById(policyId)
                    .orElseThrow(() -> new EntityNotFoundException("Policy not found with id: " + policyId));
            claim.setPolicy(policy);
            return repo.save(claim);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create Claim", e);
        }
    }

    public String upload(Long claimId, MultipartFile file) {
        try {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path path = Paths.get(uploadDir + fileName);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            Claim claim = repo.findById(claimId)
                    .orElseThrow(() -> new EntityNotFoundException("Claim not found with id: " + claimId));
            claim.setFilePath(fileName);
            repo.save(claim);
            return fileName;
        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    public Claim get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Claim not found with id: " + id));
    }

    public List<Claim> getAll() {
        try {
            return repo.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch claims", e);
        }
    }

}