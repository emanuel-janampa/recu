package com.janampa.ms_categoria.mapper;

import com.janampa.ms_categoria.dto.CategoryRequest;
import com.janampa.ms_categoria.dto.CategoryResponse;
import com.janampa.ms_categoria.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {
        return Category.builder()
                .codigoCategoria(request.getCodigoCategoria())
                .descripcion(request.getDescripcion())
                .build();
    }

    public CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .codigoCategoria(category.getCodigoCategoria())
                .descripcion(category.getDescripcion())
                .build();
    }
}