package com.technonext.centralizedwebsocketserver.service.impl;

import com.technonext.centralizedwebsocketserver.model.websocket.SessionMetadata;
import com.technonext.centralizedwebsocketserver.service.SessionManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SessionManagementServiceImpl implements SessionManagementService {

    private final Map<String, SessionMetadata> sessions = new ConcurrentHashMap<>();
    private final Map<String, Set<String>> userSessions = new ConcurrentHashMap<>();

    @Override
    public void registerSession(String sessionId, SessionMetadata metadata) {
        sessions.put(sessionId, metadata);

        if (metadata.userId() != null) {
            userSessions.computeIfAbsent(metadata.userId(), k -> ConcurrentHashMap.newKeySet())
                    .add(sessionId);
        }
    }

    @Override
    public Optional<SessionMetadata> getSession(String sessionId) {
        return Optional.ofNullable(sessions.get(sessionId));
    }

    @Override
    public Set<String> getSessionsForUser(String userId) {
        return userSessions.getOrDefault(userId, Set.of());
    }

    @Override
    public Set<String> getSessionsForRide(String rideId) {
        return sessions.values().stream()
                .filter(session -> session.subscriptions().contains("ride:" + rideId))
                .map(SessionMetadata::sessionId)
                .collect(Collectors.toSet());
    }

    @Override
    public void updateLastActivity(String sessionId) {
        SessionMetadata current = sessions.get(sessionId);
        if (current != null) {
            SessionMetadata updated = new SessionMetadata(
                    current.sessionId(),
                    current.userId(),
                    current.userRole(),
                    current.subscriptions(),
                    current.connectedAt(),
                    Instant.now()
            );
            sessions.put(sessionId, updated);
        }
    }

    @Override
    public void removeSession(String sessionId) {
        SessionMetadata session = sessions.remove(sessionId);
        if (session != null && session.userId() != null) {
            Set<String> userSessionSet = userSessions.get(session.userId());
            if (userSessionSet != null) {
                userSessionSet.remove(sessionId);
                if (userSessionSet.isEmpty()) {
                    userSessions.remove(session.userId());
                }
            }
        }
    }

    @Override
    public void addSubscription(String sessionId, String subscription) {
        SessionMetadata current = sessions.get(sessionId);
        if (current != null) {
            Set<String> newSubscriptions = new HashSet<>(current.subscriptions());
            newSubscriptions.add(subscription);

            SessionMetadata updated = new SessionMetadata(
                    current.sessionId(),
                    current.userId(),
                    current.userRole(),
                    newSubscriptions,
                    current.connectedAt(),
                    current.lastActivity()
            );
            sessions.put(sessionId, updated);
        }
    }

    @Override
    public void removeSubscription(String sessionId, String subscription) {
        SessionMetadata current = sessions.get(sessionId);
        if (current != null) {
            Set<String> newSubscriptions = new HashSet<>(current.subscriptions());
            newSubscriptions.remove(subscription);

            SessionMetadata updated = new SessionMetadata(
                    current.sessionId(),
                    current.userId(),
                    current.userRole(),
                    newSubscriptions,
                    current.connectedAt(),
                    current.lastActivity()
            );
            sessions.put(sessionId, updated);
        }
    }
}
