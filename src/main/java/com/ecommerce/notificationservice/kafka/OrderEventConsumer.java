package com.ecommerce.notificationservice.kafka;

import com.ecommerce.notificationservice.dto.OrderEventDto;
import com.ecommerce.notificationservice.model.Notification;
import com.ecommerce.notificationservice.service.NotificationService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventConsumer {

    private static final Logger logger = LoggerFactory.getLogger(OrderEventConsumer.class);

    private final NotificationService notificationService;
    private final ObjectMapper objectMapper;

    @Value("${kafka.topic.order}")
    private String topic;

    public OrderEventConsumer(NotificationService notificationService, ObjectMapper objectMapper) {
        this.notificationService = notificationService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "${kafka.topic.order}", groupId = "notification-group")
    public void consumeOrderEvent(String message) {
        logger.info("Received raw Kafka message from topic [{}]: {}", topic, message);
        try {
            OrderEventDto eventDto = objectMapper.readValue(message, OrderEventDto.class);
            Notification notification = notificationService.buildNotification(eventDto);
            notificationService.processAndLogNotification(notification);
        } catch (JsonProcessingException e) {
            logger.error("Failed to parse order event message: {} | Error: {}", message, e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error processing order event: {}", e.getMessage());
        }
    }
}
