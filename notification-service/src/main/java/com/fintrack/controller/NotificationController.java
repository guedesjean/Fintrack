package com.fintrack.controller;

import com.fintrack.dto.NotificationRequest;
import com.fintrack.dto.NotificationResponse;
import com.fintrack.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @PostMapping
    public ResponseEntity<NotificationResponse> create(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> findAll(Authentication authentication) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findAll(userId));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.markAsRead(userId, id));
    }
}
