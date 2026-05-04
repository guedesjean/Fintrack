package com.fintrack.controller;

import com.fintrack.dto.CategoryRequest;
import com.fintrack.dto.CategoryResponse;
import com.fintrack.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService service;

    @PostMapping
    public ResponseEntity<CategoryResponse> create(Authentication authentication,
                                                   @Valid @RequestBody CategoryRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> findAll(Authentication authentication) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findAll(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> findById(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.findById(userId, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> update(Authentication authentication,
                                                   @PathVariable Long id,
                                                   @Valid @RequestBody CategoryRequest request) {
        Long userId = (Long) authentication.getCredentials();

        return ResponseEntity.ok(service.update(userId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(Authentication authentication, @PathVariable Long id) {
        Long userId = (Long) authentication.getCredentials();

        service.delete(userId, id);

        return ResponseEntity.noContent().build();
    }
}
