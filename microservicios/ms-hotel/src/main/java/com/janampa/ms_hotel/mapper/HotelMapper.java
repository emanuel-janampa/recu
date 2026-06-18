package com.janampa.ms_hotel.mapper;

import com.janampa.ms_hotel.dto.HotelRequest;
import com.janampa.ms_hotel.dto.HotelResponse;
import com.janampa.ms_hotel.entity.Hotel;
import org.springframework.stereotype.Component;

@Component
public class HotelMapper {

    public Hotel toEntity(HotelRequest request) {
        return Hotel.builder()
                .codigoHotel(request.getCodigoHotel())
                .descripcion(request.getDescripcion())
                .codCiudad(request.getCodCiudad())
                .build();
    }

    public HotelResponse toResponse(Hotel hotel) {
        return HotelResponse.builder()
                .id(hotel.getId())
                .codigoHotel(hotel.getCodigoHotel())
                .descripcion(hotel.getDescripcion())
                .codCiudad(hotel.getCodCiudad())
                .build();
    }
}