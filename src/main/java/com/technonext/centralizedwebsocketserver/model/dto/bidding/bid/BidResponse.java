package com.technonext.centralizedwebsocketserver.model.dto.bidding.bid;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BidResponse {
    private String bidId;
    private String status;
    private String topicIdentifier;
}