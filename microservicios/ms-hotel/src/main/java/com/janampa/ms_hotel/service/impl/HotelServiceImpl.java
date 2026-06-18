package com.janampa.ms_hotel.service.impl;

import com.janampa.ms_hotel.dto.HotelRequest;
import com.janampa.ms_hotel.dto.HotelResponse;
import com.janampa.ms_hotel.entity.Hotel;
import com.janampa.ms_hotel.mapper.HotelMapper;
import com.janampa.ms_hotel.repository.HotelRepository;
import com.janampa.ms_hotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository repository;
    private final HotelMapper mapper;

    @Override
    @Transactional
    public HotelResponse create(HotelRequest request) {
        if (repository.existsByCodigoHotel(request.getCodigoHotel())) {
            throw new RuntimeException("El código de hotel ya se encuentra registrado");
        }
        Hotel hotel = mapper.toEntity(request);
        return mapper.toResponse(repository.save(hotel));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HotelResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Hotel no encontrado"));
    }

    @Override
    @Transactional
    public HotelResponse update(Long id, HotelRequest request) {
        Hotel hotel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel no encontrado"));

        hotel.setCodigoHotel(request.getCodigoHotel());
        hotel.setDescripcion(request.getDescripcion());
        hotel.setCodCiudad(request.getCodCiudad());

        return mapper.toResponse(repository.save(hotel));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Hotel no encontrado");
        }
        repository.deleteById(id);
    }
    @Override
    @Transactional(readOnly = true)
    public HotelResponse getByCodigo(String codigo) {
        return repository.findByCodigoHotel(codigo)
                .map(mapper::toResponse)
                .orElse(null);
    }
}