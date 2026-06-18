package com.janampa.ms_habitacion.service;

import com.janampa.ms_habitacion.dto.RoomRequest;
import com.janampa.ms_habitacion.dto.RoomResponse;
import java.util.List;

public interface RoomService {
    RoomResponse create(RoomRequest request);
    List<RoomResponse> getAll();
    RoomResponse getById(Long id);
    RoomResponse update(Long id, RoomRequest request);
    void delete(Long id);
}