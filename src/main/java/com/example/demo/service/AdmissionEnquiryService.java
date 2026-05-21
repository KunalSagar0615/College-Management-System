package com.example.demo.service;

import com.example.demo.entity.AdmissionEnquiry;
import com.example.demo.repository.AdmissionEnquiryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdmissionEnquiryService {

    @Autowired
    private AdmissionEnquiryRepository repository;

    // ================= SAVE =================
    public AdmissionEnquiry save(
            AdmissionEnquiry enquiry
    ) {

        return repository.save(enquiry);
    }

    // ================= GET ALL =================
    public List<AdmissionEnquiry> getAll() {

        return repository.findAll();
    }

    // ================= DELETE =================
    public void delete(Long id) {

        repository.deleteById(id);
    }
}