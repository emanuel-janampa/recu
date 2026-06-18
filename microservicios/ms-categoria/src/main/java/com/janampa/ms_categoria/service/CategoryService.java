package com.janampa.ms_categoria.service;

import com.janampa.ms_categoria.dto.CategoryRequest;
import com.janampa.ms_categoria.dto.CategoryResponse;
import java.util.List;

public interface CategoryService {
    CategoryResponse create(CategoryRequest request);
    List<CategoryResponse> getAll();
    CategoryResponse getById(Long id);
    CategoryResponse getByCodigo(String codigo); 
    CategoryResponse update(Long id, CategoryRequest request);
    void delete(Long id);
}