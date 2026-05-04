package com.fintrack.dto;

import com.fintrack.model.CategoryType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryResponse {
    private Long id;
    private Long userId;
    private String name;
    private CategoryType type;
}
