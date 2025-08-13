package com.technonext.centralizedwebsocketserver.model.dto.bidding.bid;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BidRequest {
    private String tripId;      // Moved from path to payload
    private String bidId;       // null = create, existing = update
    private String fromUserId;
    private String toUserId;
    private BigDecimal amount;
    private String status;      // PENDING, ACCEPTED, REJECTED
}