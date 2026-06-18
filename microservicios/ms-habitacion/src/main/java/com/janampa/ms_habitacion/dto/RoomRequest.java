package com.janampa.ms_habitacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequest {

    @NotBlank(message = "El código de habitación es obligatorio")
    @Size(max = 10)
    private String codigoHabitacion;

    @NotBlank(message = "El código de hotel es obligatorio")
    @Size(max = 10)
    private String codigoHotel;

    @NotBlank(message = "El número de habitación es obligatorio")
    @Size(max = 10)
    private String nroHabitacion;

    @NotBlank(message = "El código de categoría es obligatorio")
    @Size(max = 10)
    private String codigoCategoria;

    @NotNull(message = "La capacidad máxima es obligatoria")
    private Integer capacidadMaxima;
}