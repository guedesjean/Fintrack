package com.fintrack.controller;

import com.fintrack.dto.UpdateBalanceRequest;
import com.fintrack.dto.WalletRequest;
import com.fintrack.dto.WalletResponse;
import com.fintrack.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService service;

    @PostMapping
    public ResponseEntity<WalletResponse> create(Authentication authentication,
                                                 @Valid @RequestBody WalletRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<WalletResponse>> findAll(Authentication authentication) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findAll(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WalletResponse> findById(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findById(userId, id));
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<WalletResponse> balance(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findById(userId, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WalletResponse> update(Authentication authentication,
                                                 @PathVariable Long id,
                                                 @Valid @RequestBody WalletRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.update(userId, id, request));
    }

    @PutMapping("/{id}/balance")
    public ResponseEntity<WalletResponse> updateBalance(Authentication authentication,
                                                        @PathVariable Long id,
                                                        @Valid @RequestBody UpdateBalanceRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.updateBalance(userId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        service.delete(userId, id);

        return ResponseEntity.noContent().build();
    }
}
