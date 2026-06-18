package com.janampa.ms_categoria.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private Long id;
    private String codigoCategoria;
    private String descripcion;
}