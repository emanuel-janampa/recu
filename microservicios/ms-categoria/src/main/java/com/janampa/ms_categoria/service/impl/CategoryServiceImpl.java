package com.janampa.ms_categoria.service.impl;

import com.janampa.ms_categoria.dto.CategoryRequest;
import com.janampa.ms_categoria.dto.CategoryResponse;
import com.janampa.ms_categoria.entity.Category;
import com.janampa.ms_categoria.mapper.CategoryMapper;
import com.janampa.ms_categoria.repository.CategoryRepository;
import com.janampa.ms_categoria.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        if (repository.existsByCodigoCategoria(request.getCodigoCategoria())) {
            throw new RuntimeException("El código de categoría ya se encuentra registrado");
        }
        Category category = mapper.toEntity(request);
        return mapper.toResponse(repository.save(category));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    @Override
    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        category.setCodigoCategoria(request.getCodigoCategoria());
        category.setDescripcion(request.getDescripcion());

        return mapper.toResponse(repository.save(category));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada");
        }
        repository.deleteById(id);
    }
    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getByCodigo(String codigo) {
        return repository.findByCodigoCategoria(codigo)
                .map(mapper::toResponse)
                .orElse(null); 
    }
}