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
        // Just broadcast to all clients - no smart routing yet
        log.info("Received message: {}", message);
        messagingTemplate.convertAndSend("/topic/messages", message);
    }
}
