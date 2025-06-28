package com.technonext.centralizedwebsocketserver.service;

import com.technonext.centralizedwebsocketserver.model.websocket.GatewayMessage;

public interface MessageRoutingService {
    void routeToClients(GatewayMessage message);
    void routeToUser(GatewayMessage message);
    void routeToRide(GatewayMessage message);
    void broadcast(GatewayMessage message);
}
