package com.example.demo.service;

import com.example.demo.entity.Notification;
import com.example.demo.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    // ✅ Add notification
    public Notification addNotification(Notification notification){
        return notificationRepository.save(notification);
    }

    // ✅ Get all notifications (latest first)
    public List<Notification> getAllNotifications(){
        return notificationRepository.findAllByOrderByCreatedAtDesc();
    }

    // ✅ Update notification
    public Notification updateNotification(Long id, Notification notification){

        Notification existing = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));

        existing.setTitle(notification.getTitle());
        existing.setMessage(notification.getMessage());

        // ❌ DO NOT update createdAt here (keep original date)

        return notificationRepository.save(existing);
    }

    // ✅ Delete notification
    public void deleteNotification(Long id){

        if (!notificationRepository.existsById(id)) {
            throw new RuntimeException("Notification not found with id: " + id);
        }

        notificationRepository.deleteById(id);
    }
}