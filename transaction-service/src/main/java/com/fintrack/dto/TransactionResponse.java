package com.fintrack.dto;

import com.fintrack.model.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class TransactionResponse {
    private Long id;
    private Long userId;
    private Long walletId;
    private Long categoryId;
    private BigDecimal amount;
    private TransactionType type;
    private LocalDate transactionDate;
    private String description;
}
