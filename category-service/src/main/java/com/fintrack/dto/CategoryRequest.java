package com.fintrack.dto;

import com.fintrack.model.CategoryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryRequest {

    @NotBlank(message = "Nome da categoria é obrigatório")
    private String name;

    @NotNull(message = "Tipo da categoria é obrigatório")
    private CategoryType type;
}
