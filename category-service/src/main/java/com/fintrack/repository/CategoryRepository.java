package com.fintrack.repository;

import com.fintrack.model.Category;
import com.fintrack.model.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByUserIdAndActiveTrue(Long userId);
    Optional<Category> findByIdAndUserIdAndActiveTrue(Long id, Long userId);
    boolean existsByUserIdAndNameIgnoreCaseAndTypeAndActiveTrue(Long userId, String name, CategoryType type);
}
