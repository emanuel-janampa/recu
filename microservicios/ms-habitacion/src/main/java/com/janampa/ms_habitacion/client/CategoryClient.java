package com.janampa.ms_habitacion.client;

import com.janampa.ms_habitacion.dto.external.CategoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-categoria")
public interface CategoryClient {

    @GetMapping("/api/categories/code/{code}")
    CategoryDTO getCategoryByCode(@PathVariable("code") String code);
}