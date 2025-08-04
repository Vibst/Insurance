package com.example.ssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ssignment.entity.Policy;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
}
