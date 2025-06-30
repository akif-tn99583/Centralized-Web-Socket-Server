package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.service.impl.SessionManagementServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionManagementServiceImpl sessionService;

    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveSessions() {
        Map<String, Object> response = new HashMap<>();
        response.put("activeSessionCount", sessionService.getActiveSessionCount());
        response.put("sessions", sessionService.getAllSessions());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getSessionCount() {
        Map<String, Object> response = new HashMap<>();
        response.put("count", sessionService.getActiveSessionCount());
        return ResponseEntity.ok(response);
    }
}