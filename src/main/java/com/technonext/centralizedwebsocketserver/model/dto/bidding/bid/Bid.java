package com.technonext.centralizedwebsocketserver.model.dto.bidding.bid;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bid {
    private String bidId;
    private String tripId;
    private String fromUserId;
    private String toUserId;
    private BigDecimal amount;
    private BidStatus status;
    private LocalDateTime createdAt;

    public enum BidStatus {
        PENDING, ACCEPTED, REJECTED
    }
}