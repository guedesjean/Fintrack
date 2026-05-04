package com.fintrack.controller;

import com.fintrack.dto.UserProfileRequest;
import com.fintrack.dto.UserProfileResponse;
import com.fintrack.service.UserProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService service;

    @PostMapping
    public ResponseEntity<UserProfileResponse> create(Authentication authentication,
                                                      @Valid @RequestBody UserProfileRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(userId, request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> findMe(Authentication authentication) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findMe(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserProfileResponse> update(Authentication authentication,
                                                      @PathVariable Long id,
                                                      @Valid @RequestBody UserProfileRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.update(userId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        service.deactivate(userId, id);

        return ResponseEntity.noContent().build();
    }
}
