package com.fintrack.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class WalletResponse {
    private Long id;
    private Long userId;
    private String name;
    private BigDecimal initialBalance;
    private BigDecimal currentBalance;
}
