package com.technonext.centralizedwebsocketserver.model.dto.bidding.bid;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DriverTripDto {
    private Trip trip;
    private List<Bid> bids;
}
