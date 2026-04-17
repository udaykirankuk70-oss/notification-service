package com.ecommerce.notificationservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    private String notificationId;
    private Long userId;
    private Long orderId;
    private String subject;
    private String body;
    private LocalDateTime sentAt;
    private String status;
}
