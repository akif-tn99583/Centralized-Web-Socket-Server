package com.technonext.centralizedwebsocketserver.service;

public interface WebSocketMessageService {
    void sendToUser(String userId, Object message);
    void sendToSession(String sessionId, Object message);
    void broadcastToTopic(String topic, Object message);
    void sendToDestination(String destination, Object message);
}
