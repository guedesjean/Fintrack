package com.fintrack.controller;

import com.fintrack.dto.MonthlySummaryResponse;
import com.fintrack.dto.TransactionRequest;
import com.fintrack.dto.TransactionResponse;
import com.fintrack.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping
    public ResponseEntity<TransactionResponse> create(Authentication authentication,
                                                      @RequestHeader("Authorization") String authHeader,
                                                      @Valid @RequestBody TransactionRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(userId, authHeader, request));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> findByPeriod(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findByPeriod(userId, startDate, endDate));
    }

    @GetMapping("/monthly-summary")
    public ResponseEntity<MonthlySummaryResponse> monthlySummary(Authentication authentication,
                                                                 @RequestParam int year,
                                                                 @RequestParam int month) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.monthlySummary(userId, year, month));
    }
}
