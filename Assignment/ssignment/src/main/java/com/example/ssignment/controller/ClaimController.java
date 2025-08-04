package com.example.ssignment.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.ssignment.entity.Claim;
import com.example.ssignment.service.ClaimService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {
    @Autowired
    private ClaimService service;

    @PostMapping
    public ResponseEntity<Claim> create(@RequestBody Claim claim, @RequestParam Long policyId) {
        return ResponseEntity.ok(service.create(claim, policyId));
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam Long claimId, @RequestParam MultipartFile file)
            throws IOException {
        return ResponseEntity.ok(service.upload(claimId, file));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Claim> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Claim>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
