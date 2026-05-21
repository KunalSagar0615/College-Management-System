package com.example.demo.repository;

import com.example.demo.entity.AdmissionEnquiry;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionEnquiryRepository
        extends JpaRepository<AdmissionEnquiry, Long> {
}