package com.technonext.centralizedwebsocketserver.service.impl;

import com.technonext.centralizedwebsocketserver.model.websocket.GatewayMessage;
import com.technonext.centralizedwebsocketserver.service.MessageRoutingService;
import com.technonext.centralizedwebsocketserver.service.SessionManagementService;
import com.technonext.centralizedwebsocketserver.service.WebSocketMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MessageRoutingServiceImpl implements MessageRoutingService {

    private final WebSocketMessageService webSocketService;
    private final SessionManagementService sessionService;

    @Override
    public void routeToClients(GatewayMessage message) {
//        switch (message.targetType()) {
//            case "user" -> routeToUser(message);
//            case "ride" -> routeToRide(message);
//            case "broadcast" -> broadcast(message);
//            default -> log.warn("Unknown target type: {}", message.targetType());
//        }
    }

    @Override
    public void routeToUser(GatewayMessage message) {
//        Set<String> sessions = sessionService.getSessionsForUser(message.targetId());
//        sessions.forEach(sessionId ->
//                webSocketService.sendToSession(sessionId, message.payload())
//        );
    }

    @Override
    public void routeToRide(GatewayMessage message) {
//        Set<String> sessions = sessionService.getSessionsForRide(message.targetId());
//        sessions.forEach(sessionId ->
//                webSocketService.sendToSession(sessionId, message.payload())
//        );
    }

    @Override
    public void broadcast(GatewayMessage message) {
//        webSocketService.broadcastToTopic(message.destination(), message.payload());
    }
}