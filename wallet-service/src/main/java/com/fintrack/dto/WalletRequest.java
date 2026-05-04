package com.fintrack.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WalletRequest {

    @NotBlank(message = "Nome da carteira é obrigatório")
    private String name;

    @NotNull(message = "Saldo inicial é obrigatório")
    @DecimalMin(value = "0.00", message = "Saldo inicial não pode ser negativo")
    private BigDecimal initialBalance;
}
