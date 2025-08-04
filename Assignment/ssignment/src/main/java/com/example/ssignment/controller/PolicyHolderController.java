package com.example.ssignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ssignment.entity.PolicyHolder;
import com.example.ssignment.service.PolicyHolderService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/policyholders")
public class PolicyHolderController {
    @Autowired
    private PolicyHolderService service;

    @PostMapping
    public ResponseEntity<PolicyHolder> create(@RequestBody PolicyHolder p) {
        return ResponseEntity.ok(service.create(p));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PolicyHolder> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }
}
