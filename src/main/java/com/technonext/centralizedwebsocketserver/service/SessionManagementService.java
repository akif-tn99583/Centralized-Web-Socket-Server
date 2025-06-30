package com.technonext.centralizedwebsocketserver.service;

import com.technonext.centralizedwebsocketserver.model.websocket.SessionMetadata;

import java.util.*;

public interface SessionManagementService {
    void registerSession(String sessionId, SessionMetadata metadata);
    Optional<SessionMetadata> getSession(String sessionId);
    Set<String> getSessionsForUser(String userId);
    Set<String> getSessionsForRide(String rideId);
    void updateLastActivity(String sessionId);
    void removeSession(String sessionId);
    void addSubscription(String sessionId, String subscription);
    void removeSubscription(String sessionId, String subscription);
    int getActiveSessionCount();
    Map<String, SessionMetadata> getAllSessions();
    Set<String> getAllActiveSessions();
}
