package com.example.demo.controller;

import com.example.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    @Autowired private UserService userService;
    @Autowired private NotificationService notificationService;
    @Autowired private GalleryService galleryService;
    @Autowired private LoginLogService logService;

    @GetMapping("/dashboard")
    public Map<String, Object> getReport() {

        Map<String, Object> data = new HashMap<>();

        data.put("students", userService.getAllStudents());
        data.put("notices", notificationService.getAllNotifications());
        data.put("gallery", galleryService.getAllPhotos());
        data.put("logs", logService.getAll());

        return data;
    }
}