package com.example.demo.service;

import com.example.demo.entity.ContactMessage;
import com.example.demo.repository.ContactRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    // ================= SAVE =================
    public ContactMessage save(
            ContactMessage contact
    ) {

        return repository.save(contact);
    }

    // ================= GET ALL =================
    public List<ContactMessage> getAll() {

        return repository.findAll();
    }

    // ================= DELETE =================
    public void delete(Long id) {

        repository.deleteById(id);
    }
}