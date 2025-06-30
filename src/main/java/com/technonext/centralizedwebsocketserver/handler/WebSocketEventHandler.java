package com.technonext.centralizedwebsocketserver.handler;

import com.technonext.centralizedwebsocketserver.model.websocket.SessionMetadata;
import com.technonext.centralizedwebsocketserver.service.SessionManagementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.time.Instant;
import java.util.HashSet;

@Component
@RequiredArgsConstructor
@Slf4j
public class WebSocketEventHandler {

    private final SessionManagementService sessionService;

    @EventListener
    public void handleWebSocketConnect(SessionConnectedEvent event) {
        String sessionId = extractSessionId(event);

        SessionMetadata metadata = new SessionMetadata(
                sessionId,
                null, // User ID will be set later when we add authentication
                null, // User role will be set later
                new HashSet<>(), // Empty subscriptions initially
                Instant.now(),
                Instant.now()
        );

        sessionService.registerSession(sessionId, metadata);
        log.info("WebSocket connection established: {} - Total sessions: {}",
                sessionId, sessionService.getActiveSessionCount());
    }

    @EventListener
    public void handleWebSocketDisconnect(SessionDisconnectEvent event) {
        String sessionId = event.getSessionId();
        sessionService.removeSession(sessionId);
        log.info("WebSocket connection closed: {} - Remaining sessions: {}",
                sessionId, sessionService.getActiveSessionCount());
    }

    private String extractSessionId(SessionConnectedEvent event) {
        return event.getMessage().getHeaders()
                .get("simpSessionId", String.class);
    }
}