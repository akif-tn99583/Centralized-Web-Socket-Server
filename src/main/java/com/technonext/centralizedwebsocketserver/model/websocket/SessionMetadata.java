package com.technonext.centralizedwebsocketserver.model.websocket;

import java.time.Instant;
import java.util.Set;

public record SessionMetadata(
        String sessionId,
        String userId,               // null if not authenticated
        String userRole,             // "driver", "rider", null
        Set<String> subscriptions,   // Topics/rides user is interested in
        Instant connectedAt,
        Instant lastActivity
) {}
