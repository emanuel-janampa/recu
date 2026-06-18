package com.janampa.ms_hotel.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HotelResponse {
    private Long id;
    private String codigoHotel;
    private String descripcion;
    private String codCiudad;
}