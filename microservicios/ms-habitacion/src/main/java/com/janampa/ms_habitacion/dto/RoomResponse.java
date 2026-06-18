package com.janampa.ms_habitacion.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {
    private Long id;
    private String codigoHabitacion;
    private String codigoHotel;
    private String nroHabitacion;
    private String codigoCategoria;
    private Integer capacidadMaxima;
}