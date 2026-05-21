package com.example.demo.service;

import com.example.demo.entity.LoginLog;
import com.example.demo.repository.LoginLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LoginLogService {

    @Autowired
    private LoginLogRepository repo;

    // ================= SAVE LOGIN =================
    public LoginLog save(LoginLog log) {
        return repo.save(log);
    }

    // ================= GET ALL =================
    public List<LoginLog> getAll() {
        return repo.findAllByOrderByLoginTimeDesc();
    }

    // ================= DELETE =================
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    // ================= LOGOUT UPDATE =================
    public LoginLog logout(Long id) {
        Optional<LoginLog> optional = repo.findById(id);

        if (optional.isPresent()) {
            LoginLog log = optional.get();
            log.setLogoutTime(LocalDateTime.now());
            return repo.save(log);
        }

        return null;
    }
}