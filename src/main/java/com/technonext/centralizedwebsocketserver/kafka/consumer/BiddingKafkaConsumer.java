package com.technonext.centralizedwebsocketserver.kafka.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.kafka.KafkaMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class BiddingKafkaConsumer {

    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "bidding.trip.created")
    public void handleTripCreated(@Payload String messageJson) {
        try {
            KafkaMessage message = objectMapper.readValue(messageJson, KafkaMessage.class);
            log.info("Received trip created from Kafka: {}", message.getType());

            // Broadcast to all drivers - new trip available
            messagingTemplate.convertAndSend("/topic/trips/new", message.getPayload());
            log.info("Broadcasted new trip to all drivers");
        } catch (Exception e) {
            log.error("Error broadcasting trip created: {}", e.getMessage());
        }
    }

    @KafkaListener(topics = "bidding.new.bid")
    public void handleNewBid(@Payload String messageJson) {
        try {
            KafkaMessage message = objectMapper.readValue(messageJson, KafkaMessage.class);
            log.info("Received new bid from Kafka for user: {}", message.getTargetUserId());

            messagingTemplate.convertAndSendToUser(
                    message.getTargetUserId(),
                    "/queue/bids",
                    message.getPayload()
            );
            log.info("Sent new bid to user: {}", message.getTargetUserId());
        } catch (Exception e) {
            log.error("Error sending new bid: {}", e.getMessage());
        }
    }

    @KafkaListener(topics = "bidding.bid.status")
    public void handleBidStatus(@Payload String messageJson) {
        try {
            KafkaMessage message = objectMapper.readValue(messageJson, KafkaMessage.class);
            log.info("Received bid status from Kafka for user: {}", message.getTargetUserId());

            messagingTemplate.convertAndSendToUser(
                    message.getTargetUserId(),
                    "/queue/bid-status",
                    message.getPayload()
            );
            log.info("Sent bid status to user: {}", message.getTargetUserId());
        } catch (Exception e) {
            log.error("Error sending bid status: {}", e.getMessage());
        }
    }
}