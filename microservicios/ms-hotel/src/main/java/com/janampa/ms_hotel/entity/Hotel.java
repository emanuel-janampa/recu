package com.janampa.ms_hotel.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hoteles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "codigo_hotel", nullable = false, unique = true, length = 10)
    private String codigoHotel;

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Column(name = "cod_ciudad", nullable = false, length = 10)
    private String codCiudad;
}