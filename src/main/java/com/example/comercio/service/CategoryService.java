package com.example.comercio.service;

import com.example.comercio.dto.category.CategoryRequest;
import com.example.comercio.dto.category.CategoryResponse;
import com.example.comercio.dto.common.PageResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(CategoryRequest request);

    CategoryResponse updateCategory(Long id, CategoryRequest request);

    void deleteCategory(Long id);

    CategoryResponse getCategoryById(Long id);

    PageResponse<CategoryResponse> getAllCategories(
            int page,
            int size,
            String sortBy,
            String sortDir
    );

}