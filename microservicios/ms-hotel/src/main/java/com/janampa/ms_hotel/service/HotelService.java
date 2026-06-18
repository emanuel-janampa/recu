package com.janampa.ms_hotel.service;

import com.janampa.ms_hotel.dto.HotelRequest;
import com.janampa.ms_hotel.dto.HotelResponse;
import java.util.List;

public interface HotelService {
    HotelResponse create(HotelRequest request);
    List<HotelResponse> getAll();
    HotelResponse getById(Long id);
    HotelResponse getByCodigo(String codigo);
    HotelResponse update(Long id, HotelRequest request);
    void delete(Long id);
}