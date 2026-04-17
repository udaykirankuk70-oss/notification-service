package com.ecommerce.notificationservice.service;

import com.ecommerce.notificationservice.dto.OrderEventDto;
import com.ecommerce.notificationservice.model.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    public Notification buildNotification(OrderEventDto eventDto) {
        String notificationId = UUID.randomUUID().toString();

        String subject;
        String status = eventDto.getStatus();
        if ("CONFIRMED".equals(status) || "PENDING".equals(status)) {
            subject = "Order Confirmed - Order #" + eventDto.getOrderId();
        } else if ("CANCELLED".equals(status)) {
            subject = "Order Cancelled - Order #" + eventDto.getOrderId();
        } else {
            subject = "Order Update - Order #" + eventDto.getOrderId();
        }

        String body = "Dear Customer (User ID: " + eventDto.getUserId() + "),\n" +
                eventDto.getMessage() + "\n" +
                "Order ID: " + eventDto.getOrderId() + "\n" +
                "Product ID: " + eventDto.getProductId() + "\n" +
                "Quantity: " + eventDto.getQuantity() + "\n" +
                "Total Price: $" + eventDto.getTotalPrice() + "\n" +
                "Status: " + eventDto.getStatus() + "\n" +
                "Thank you for shopping with us!";

        return Notification.builder()
                .notificationId(notificationId)
                .userId(eventDto.getUserId())
                .orderId(eventDto.getOrderId())
                .subject(subject)
                .body(body)
                .sentAt(LocalDateTime.now())
                .status("SENT")
                .build();
    }

    public void processAndLogNotification(Notification notification) {
        // In a real system this would send an email/SMS to the customer
        logger.info("--------------------------------------------------");
        logger.info("NOTIFICATION DETAILS:");
        logger.info("Notification ID : {}", notification.getNotificationId());
        logger.info("User ID         : {}", notification.getUserId());
        logger.info("Order ID        : {}", notification.getOrderId());
        logger.info("Subject         : {}", notification.getSubject());
        logger.info("Body            :\n{}", notification.getBody());
        logger.info("Sent At         : {}", notification.getSentAt());
        logger.info("Status          : {}", notification.getStatus());
        logger.info("--------------------------------------------------");
    }
}
