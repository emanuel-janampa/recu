package com.janampa.ms_habitacion.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "habitaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "codigo_habitacion", nullable = false, unique = true, length = 10)
    private String codigoHabitacion;

    @Column(name = "codigo_hotel", nullable = false, length = 10)
    private String codigoHotel;

    @Column(name = "nro_habitacion", nullable = false, length = 10)
    private String nroHabitacion;

    @Column(name = "codigo_categoria", nullable = false, length = 10)
    private String codigoCategoria;

    @Column(name = "capacidad_maxima", nullable = false)
    private Integer capacidadMaxima;
}