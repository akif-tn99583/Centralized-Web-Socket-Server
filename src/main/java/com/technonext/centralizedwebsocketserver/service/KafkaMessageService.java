package com.technonext.centralizedwebsocketserver.service;

public interface KafkaMessageService {
    void publishMessage(String topic, Object message);
    void publishMessage(String topic, String key, Object message);
}