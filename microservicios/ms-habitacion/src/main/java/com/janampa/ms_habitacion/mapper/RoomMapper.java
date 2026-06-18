package com.janampa.ms_habitacion.mapper;

import com.janampa.ms_habitacion.dto.RoomRequest;
import com.janampa.ms_habitacion.dto.RoomResponse;
import com.janampa.ms_habitacion.entity.Room;
import org.springframework.stereotype.Component;

@Component
public class RoomMapper {

    public Room toEntity(RoomRequest request) {
        return Room.builder()
                .codigoHabitacion(request.getCodigoHabitacion())
                .codigoHotel(request.getCodigoHotel())
                .nroHabitacion(request.getNroHabitacion())
                .codigoCategoria(request.getCodigoCategoria())
                .capacidadMaxima(request.getCapacidadMaxima())
                .build();
    }

    public RoomResponse toResponse(Room room) {
        return RoomResponse.builder()
                .id(room.getId())
                .codigoHabitacion(room.getCodigoHabitacion())
                .codigoHotel(room.getCodigoHotel())
                .nroHabitacion(room.getNroHabitacion())
                .codigoCategoria(room.getCodigoCategoria())
                .capacidadMaxima(room.getCapacidadMaxima())
                .build();
    }
}