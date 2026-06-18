package com.janampa.ms_categoria.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "codigo_categoria", nullable = false, unique = true, length = 10)
    private String codigoCategoria;

    @Column(nullable = false, length = 100)
    private String descripcion;
}