package com.janampa.ms_categoria.repository;

import com.janampa.ms_categoria.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByCodigoCategoria(String codigoCategoria);
    boolean existsByCodigoCategoria(String codigoCategoria);
}