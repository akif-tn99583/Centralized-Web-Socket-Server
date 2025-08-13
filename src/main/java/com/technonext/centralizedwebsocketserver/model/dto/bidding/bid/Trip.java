package com.technonext.centralizedwebsocketserver.model.dto.bidding.bid;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trip {
    private String tripId;
    private String passengerId;
    private String pickup;
    private String destination;
    private TripStatus status;
    private LocalDateTime createdAt;
    private String websocketTopic;
    private BigDecimal initialAmount;  // Passenger's starting price
    private BigDecimal finalAmount;    // Final accepted bid amount

    public enum TripStatus {
        ACTIVE, DONE, CANCELLED
    }
}