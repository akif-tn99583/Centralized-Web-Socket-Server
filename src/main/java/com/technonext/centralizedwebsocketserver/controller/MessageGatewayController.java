package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.model.websocket.GatewayMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class MessageGatewayController {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @MessageMapping("/send")
    public void handleMessage(@Payload GatewayMessage message) {
        // Just forward to Kafka - no complex routing yet
        kafkaTemplate.send("client-messages", message.payload());
    }
}