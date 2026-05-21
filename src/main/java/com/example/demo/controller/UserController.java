package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.entity.LoginLog;
import com.example.demo.service.UserService;
import com.example.demo.service.LoginLogService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

	
    @Autowired
    private UserService userService;

    @Autowired
    private LoginLogService logService;
    

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User savedUser = userService.register(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        Optional<User> u = userService.login(user.getEmail(), user.getPassword());

        if (u.isPresent()) {

            LoginLog log = new LoginLog();
            log.setUserEmail(u.get().getEmail());
           
            log.setRole("STUDENT");


            logService.save(log);

            return ResponseEntity.ok(u.get());
        }

        return ResponseEntity.status(401).body("Invalid Email or Password ❌");
    }

    @GetMapping("/students")
    public ResponseEntity<List<User>> getStudents() {
        return ResponseEntity.ok(userService.getAllStudents());
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(userService.getStudentById(id));
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Student not found ❌");
        }
    }

    @PostMapping("/students")
    public ResponseEntity<?> add(@RequestBody User user) {
        try {
            
            User saved = userService.addStudent(user);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to add student ❌");
        }
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody User user) {
        try {
            User updated = userService.updateStudent(id, user);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Update failed ❌");
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            userService.deleteStudent(id);
            return ResponseEntity.ok("Student Deleted Successfully 🗑️");
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Delete failed ❌");
        }
    }
}