package com.fintrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationRequest {

    @NotNull(message = "Usuário é obrigatório")
    private Long userId;

    @NotBlank(message = "Mensagem é obrigatória")
    private String message;
}
