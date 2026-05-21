package com.example.demo.repository;

import com.example.demo.entity.ContactMessage;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository
        extends JpaRepository<ContactMessage, Long> {
}