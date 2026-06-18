package com.janampa.ms_habitacion.dto.external;

import lombok.*;

@Data
public class HotelDTO {
    private Long id;
    private String codigoHotel;
    private String descripcion;
    private String codCiudad;
}