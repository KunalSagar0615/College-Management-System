package com.example.demo.controller;

import com.example.demo.entity.LoginLog;
import com.example.demo.service.LoginLogService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    @Autowired
    private LoginLogService service;

    // ================= GET ALL =================
    @GetMapping
    public List<LoginLog> getLogs() {

        return service.getAll();
    }

    // ================= ADD LOGIN =================
    @PostMapping("/add")
    public LoginLog addLog(
            @RequestBody LoginLog log
    ) {

        return service.save(log);
    }

    // ================= LOGOUT =================
    @PutMapping("/logout/{id}")
    public LoginLog logout(
            @PathVariable Long id
    ) {

        return service.logout(id);
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public String deleteLog(
            @PathVariable Long id
    ) {

        service.deleteById(id);

        return "Log deleted successfully";
    }

    // ================= TEST =================
    @GetMapping("/test")
    public String test() {

        return "Log API Working ✅";
    }
}