package com.example.demo.controller;

import com.example.demo.entity.AdmissionEnquiry;
import com.example.demo.service.AdmissionEnquiryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enquiry")
public class AdmissionEnquiryController {

    @Autowired
    private AdmissionEnquiryService service;

    // ================= SAVE =================
    @PostMapping("/add")
    public AdmissionEnquiry addEnquiry(
            @RequestBody AdmissionEnquiry enquiry
    ) {

        return service.save(enquiry);
    }

    // ================= GET ALL =================
    @GetMapping("/all")
    public List<AdmissionEnquiry> getAll() {

        return service.getAll();
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ) {

        service.delete(id);

        return "Enquiry Deleted Successfully";
    }
}