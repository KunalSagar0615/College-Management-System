package com.example.demo.controller;

import com.example.demo.entity.Notification;
import com.example.demo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*") // ✅ allow all (dev friendly)
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // ✅ Add Notification
    @PostMapping("/add")
    public ResponseEntity<Notification> addNotification(@RequestBody Notification notification) {
        Notification saved = notificationService.addNotification(notification);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ✅ Get All Notifications
    @GetMapping("/all")
    public ResponseEntity<List<Notification>> getNotifications() {
        List<Notification> list = notificationService.getAllNotifications();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // ✅ Update Notification
    @PutMapping("/update/{id}")
    public ResponseEntity<Notification> updateNotification(
            @PathVariable Long id,
            @RequestBody Notification notification) {

        Notification updated = notificationService.updateNotification(id, notification);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // ✅ Delete Notification
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return new ResponseEntity<>("Notification deleted successfully", HttpStatus.OK);
    }
}