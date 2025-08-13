package com.technonext.centralizedwebsocketserver.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KafkaMessage {
    private String type;          // "BID_REQUEST", "TRIP_CREATED", "NEW_BID", etc.
    private String targetUserId;  // For unicast messages, null for broadcast
    private Object payload;       // The actual data (BidRequest, Trip, Bid, etc.)
    private LocalDateTime timestamp;
}