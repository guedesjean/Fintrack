package com.fintrack.service;

import com.fintrack.dto.CategoryRequest;
import com.fintrack.dto.CategoryResponse;
import com.fintrack.exception.BusinessException;
import com.fintrack.exception.ResourceNotFoundException;
import com.fintrack.model.Category;
import com.fintrack.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryResponse create(Long userId, CategoryRequest request) {
        if (repository.existsByUserIdAndNameIgnoreCaseAndTypeAndActiveTrue(
                userId,
                request.getName(),
                request.getType()
        )) {
            throw new BusinessException("Categoria já cadastrada para esse tipo");
        }

        Category category = Category.builder()
                .userId(userId)
                .name(request.getName())
                .type(request.getType())
                .active(true)
                .build();

        return toResponse(repository.save(category));
    }

    public List<CategoryResponse> findAll(Long userId) {
        return repository.findByUserIdAndActiveTrue(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CategoryResponse findById(Long userId, Long id) {
        return repository.findByIdAndUserIdAndActiveTrue(id, userId)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
    }

    public CategoryResponse update(Long userId, Long id, CategoryRequest request) {
        Category category = getCategory(userId, id);

        category.setName(request.getName());
        category.setType(request.getType());

        return toResponse(repository.save(category));
    }

    public void delete(Long userId, Long id) {
        Category category = getCategory(userId, id);

        category.setActive(false);
        repository.save(category);
    }

    private Category getCategory(Long userId, Long id) {
        return repository.findByIdAndUserIdAndActiveTrue(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
    }

    private CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .userId(category.getUserId())
                .name(category.getName())
                .type(category.getType())
                .build();
    }
}
