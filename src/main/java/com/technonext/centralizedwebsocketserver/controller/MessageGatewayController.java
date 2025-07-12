package com.technonext.centralizedwebsocketserver.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class MessageGatewayController {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @MessageMapping("/send")
    public void handleMessage(@Payload String message) {
        log.info("Received message: {}", message);
        kafkaTemplate.send("client-messages", message);
    }

    // Add these for Android compatibility
    @MessageMapping("/chat/send")
    public void handleChatMessage(@Payload String message) {
        log.info("Received chat message: {}", message);
        kafkaTemplate.send("chat-messages", message);
    }

    @MessageMapping("/notification/send")
    public void handleNotification(@Payload String message) {
        log.info("Received notification: {}", message);
        kafkaTemplate.send("notifications", message);
    }
}