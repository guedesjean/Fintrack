package com.fintrack.service;

import com.fintrack.dto.CategoryRequest;
import com.fintrack.dto.CategoryResponse;
import com.fintrack.model.Category;
import com.fintrack.model.CategoryType;
import com.fintrack.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository repository;

    @InjectMocks
    private CategoryService service;

    @Test
    void create_shouldCreateCategorySuccessfully() {
        CategoryRequest request = new CategoryRequest();
        request.setName("Alimentação");
        request.setType(CategoryType.EXPENSE);

        Category saved = Category.builder()
                .id(1L)
                .userId(1L)
                .name("Alimentação")
                .type(CategoryType.EXPENSE)
                .active(true)
                .build();

        when(repository.existsByUserIdAndNameIgnoreCaseAndTypeAndActiveTrue(anyLong(), anyString(), any()))
                .thenReturn(false);
        when(repository.save(any(Category.class))).thenReturn(saved);

        CategoryResponse response = service.create(1L, request);

        assertEquals("Alimentação", response.getName());
        assertEquals(CategoryType.EXPENSE, response.getType());
    }
}
