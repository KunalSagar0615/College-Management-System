package com.example.demo.service;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    // ================= REGISTER =================
    public Admin register(Admin admin) {

        if (adminRepository.findByEmail(admin.getEmail()).isPresent()) {

            throw new RuntimeException(
                    "Admin Email already registered ❌"
            );
        }

        return adminRepository.save(admin);
    }

    // ================= LOGIN =================
    public Optional<Admin> login(
            String email,
            String password
    ) {

        Optional<Admin> admin =
                adminRepository.findByEmail(email);

        if (admin.isPresent() &&
                admin.get().getPassword().equals(password)) {

            return admin;
        }

        return Optional.empty();
    }

    // ================= GET ADMIN =================
    public Admin getAdminById(Long id) {

        return adminRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Admin Not Found ❌"
                        ));
    }
}