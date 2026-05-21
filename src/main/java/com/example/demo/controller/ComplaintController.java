package com.example.demo.controller;

import com.example.demo.entity.Complaint;
import com.example.demo.service.ComplaintService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin("*")
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    // ================= SAVE =================
    @PostMapping
    public Complaint save(
            @RequestBody Complaint complaint
    ) {

        return service.save(complaint);
    }

    // ================= GET ALL =================
    @GetMapping
    public List<Complaint> getAll() {

        return service.getAll();
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ) {

        service.delete(id);

        return "Complaint Deleted Successfully ✅";
    }
}