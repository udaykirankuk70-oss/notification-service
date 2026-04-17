package com.ecommerce.notificationservice.controller;

import com.ecommerce.notificationservice.dto.OrderEventDto;
import com.ecommerce.notificationservice.model.Notification;
import com.ecommerce.notificationservice.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Notification Service is running on port 8084");
    }

    @PostMapping("/test")
    public ResponseEntity<Notification> testNotification(@RequestBody OrderEventDto eventDto) {
        Notification notification = notificationService.buildNotification(eventDto);
        notificationService.processAndLogNotification(notification);
        return ResponseEntity.ok(notification);
    }
}
