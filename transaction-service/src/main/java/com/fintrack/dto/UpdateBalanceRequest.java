package com.fintrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class UpdateBalanceRequest {
    private BigDecimal amount;
    private String type;
}
