package com.janampa.ms_hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HotelRequest {

    @NotBlank(message = "El código de hotel es obligatorio")
    @Size(max = 10, message = "El código no puede superar los 10 caracteres")
    private String codigoHotel;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 100, message = "La descripción no puede superar los 100 caracteres")
    private String descripcion;

    @NotBlank(message = "El código de ciudad es obligatorio")
    @Size(max = 10, message = "El código de ciudad no puede superar los 10 caracteres")
    private String codCiudad;
}