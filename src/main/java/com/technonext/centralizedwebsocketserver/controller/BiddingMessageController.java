package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.kafka.producer.BiddingKafkaProducer;
import com.technonext.centralizedwebsocketserver.model.dto.bidding.bid.BidRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@Slf4j
@RequiredArgsConstructor
public class BiddingMessageController {

    private final BiddingKafkaProducer biddingKafkaProducer;

    @MessageMapping("/bid")
    public void processBid(@Payload BidRequest request) {
        log.info("Received bid via WebSocket: trip {} from {} to {}",
                request.getTripId(), request.getFromUserId(), request.getToUserId());

        biddingKafkaProducer.publishBidRequest(request);
    }
}