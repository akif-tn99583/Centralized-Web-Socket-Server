package com.technonext.centralizedwebsocketserver.service.impl;

import com.technonext.centralizedwebsocketserver.service.WebSocketMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class WebSocketMessageServiceImpl implements WebSocketMessageService {

    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public void sendToUser(String userId, Object message) {
        messagingTemplate.convertAndSendToUser(userId, "/queue/messages", message);
    }

    @Override
    public void sendToSession(String sessionId, Object message) {
        messagingTemplate.convertAndSendToUser(sessionId, "/queue/messages", message,
                Map.of("simp-session-id", sessionId));
    }

    @Override
    public void broadcastToTopic(String topic, Object message) {
        messagingTemplate.convertAndSend("/topic/" + topic, message);
    }

    @Override
    public void sendToDestination(String destination, Object message) {
        messagingTemplate.convertAndSend(destination, message);
    }
}
