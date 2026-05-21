package com.example.demo.controller;

import com.example.demo.entity.Admin;
import com.example.demo.entity.LoginLog;

import com.example.demo.service.AdminService;
import com.example.demo.service.LoginLogService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private LoginLogService logService;

    // ================= REGISTER =================
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody Admin admin
    ) {

        try {

            Admin savedAdmin =
                    adminService.register(admin);

            return ResponseEntity.ok(savedAdmin);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Admin admin
    ) {

        Optional<Admin> a =
                adminService.login(
                        admin.getEmail(),
                        admin.getPassword()
                );

        if (a.isPresent()) {

            // 🔥 SAVE LOGIN ACTIVITY
            LoginLog log = new LoginLog();

            log.setUserEmail(
                    a.get().getEmail()
            );

            log.setRole("ADMIN");

            logService.save(log);

            return ResponseEntity.ok(a.get());
        }

        return ResponseEntity
                .status(401)
                .body("Invalid Admin Credentials ❌");
    }

    // ================= GET ADMIN =================
    @GetMapping("/{id}")
    public ResponseEntity<?> getAdmin(
            @PathVariable Long id
    ) {

        try {

            Admin admin =
                    adminService.getAdminById(id);

            return ResponseEntity.ok(admin);

        } catch (Exception e) {

            return ResponseEntity
                    .status(404)
                    .body(e.getMessage());
        }
    }
}