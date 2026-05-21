package com.example.demo.service;

import com.example.demo.entity.Complaint;
import com.example.demo.repository.ComplaintRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repository;

    // ================= SAVE =================
    public Complaint save(
            Complaint complaint
    ) {

        return repository.save(complaint);
    }

    // ================= GET ALL =================
    public List<Complaint> getAll() {

        return repository.findAll();
    }

    // ================= DELETE =================
    public void delete(Long id) {

        repository.deleteById(id);
    }
}