package com.technonext.centralizedwebsocketserver.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaMessageListener {

    private final SimpMessagingTemplate messagingTemplate;

    @KafkaListener(topics = {"test-topic"})
    public void handleMessage(String message) {
        log.info("Received message: {}", message);
        messagingTemplate.convertAndSend("/topic/messages", message);
    }

    // Add this for chat messages
    @KafkaListener(topics = {"chat-messages"})
    public void handleChatMessage(String message) {
        log.info("Received chat message: {}", message);
        messagingTemplate.convertAndSend("/topic/chat", message);
    }
}
