package com.technonext.centralizedwebsocketserver.kafka.producer;

import com.technonext.centralizedwebsocketserver.kafka.KafkaMessage;
import com.technonext.centralizedwebsocketserver.model.dto.bidding.bid.BidRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class BiddingKafkaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishBidRequest(BidRequest request) {
        KafkaMessage kafkaMessage = new KafkaMessage(
                "BID_REQUEST",
                request.getToUserId(),
                request,
                LocalDateTime.now()
        );

        kafkaTemplate.send("websocket.bid.placed", kafkaMessage);
        log.info("Published bid request to Kafka for trip: {}", request.getTripId());
    }
}