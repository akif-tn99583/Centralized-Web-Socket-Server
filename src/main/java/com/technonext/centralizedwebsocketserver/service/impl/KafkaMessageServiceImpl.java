package com.technonext.centralizedwebsocketserver.service.impl;

import com.technonext.centralizedwebsocketserver.service.KafkaMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaMessageServiceImpl implements KafkaMessageService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public void publishMessage(String topic, Object message) {
        try {
            kafkaTemplate.send(topic, message)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.error("Failed to send message to topic: {}", topic, ex);
                        } else {
                            log.debug("Message sent successfully to topic: {} with offset: {}",
                                    topic, result.getRecordMetadata().offset());
                        }
                    });
        } catch (Exception e) {
            log.error("Error publishing message to topic: {}", topic, e);
            throw new RuntimeException("Failed to publish message to Kafka", e);
        }
    }

    @Override
    public void publishMessage(String topic, String key, Object message) {
        try {
            kafkaTemplate.send(topic, key, message)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.error("Failed to send message with key: {} to topic: {}", key, topic, ex);
                        } else {
                            log.debug("Message with key: {} sent successfully to topic: {} with offset: {}",
                                    key, topic, result.getRecordMetadata().offset());
                        }
                    });
        } catch (Exception e) {
            log.error("Error publishing message with key: {} to topic: {}", key, topic, e);
            throw new RuntimeException("Failed to publish message to Kafka", e);
        }
    }

    /**
     * Synchronous send - use sparingly, mainly for critical messages
     */
    public void publishMessageSync(String topic, Object message) {
        try {
            SendResult<String, Object> result = kafkaTemplate.send(topic, message).get();
            log.debug("Message sent synchronously to topic: {} with offset: {}",
                    topic, result.getRecordMetadata().offset());
        } catch (Exception e) {
            log.error("Error publishing message synchronously to topic: {}", topic, e);
            throw new RuntimeException("Failed to publish message to Kafka synchronously", e);
        }
    }
}
