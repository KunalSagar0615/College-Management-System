package com.example.demo.controller;

import com.example.demo.entity.ContactMessage;
import com.example.demo.service.ContactService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactService service;

    // ================= SAVE =================
    @PostMapping("/add")
    public ContactMessage add(
            @RequestBody ContactMessage contact
    ) {

        return service.save(contact);
    }

    // ================= GET ALL =================
    @GetMapping("/all")
    public List<ContactMessage> getAll() {

        return service.getAll();
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ) {

        service.delete(id);

        return "Deleted Successfully";
    }
}