package com.janampa.ms_habitacion.service.impl;

import com.janampa.ms_habitacion.client.CategoryClient;
import com.janampa.ms_habitacion.client.HotelClient;
import com.janampa.ms_habitacion.dto.RoomRequest;
import com.janampa.ms_habitacion.dto.RoomResponse;
import com.janampa.ms_habitacion.dto.external.CategoryDTO;
import com.janampa.ms_habitacion.dto.external.HotelDTO;
import com.janampa.ms_habitacion.entity.Room;
import com.janampa.ms_habitacion.mapper.RoomMapper;
import com.janampa.ms_habitacion.repository.RoomRepository;
import com.janampa.ms_habitacion.service.RoomService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository repository;
    private final RoomMapper mapper;
    
    private final HotelClient hotelClient;
    private final CategoryClient categoryClient;

    @Override
    @Transactional
    @CircuitBreaker(name = "hotelCategoryCB", fallbackMethod = "fallbackCreateRoom")
    public RoomResponse create(RoomRequest request) {

        if (repository.existsByCodigoHabitacion(request.getCodigoHabitacion())) {
            throw new RuntimeException("El código de la habitación ya se encuentra registrado.");
        }

        // Validación remota mediante Feign Client
        HotelDTO hotel = hotelClient.getHotelByCode(request.getCodigoHotel());
        if (hotel == null) {
            throw new RuntimeException("No se puede registrar habitación: El Hotel especificado no existe.");
        }

        CategoryDTO category = categoryClient.getCategoryByCode(request.getCodigoCategoria());
        if (category == null) {
            throw new RuntimeException("No se puede registrar habitación: La Categoría especificada no existe.");
        }

        Room room = mapper.toEntity(request);
        return mapper.toResponse(repository.save(room));
    }

    // Fallback del Circuit Breaker ante fallos de comunicación de infraestructura
    public RoomResponse fallbackCreateRoom(RoomRequest request, Throwable e) {
        throw new RuntimeException("Los servicios de validación (Hotel o Categoría) no están disponibles. " +
                "El registro de la habitación se detuvo para proteger la integridad del sistema.");
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));
    }

    @Override
    @Transactional
    @CircuitBreaker(name = "hotelCategoryCB", fallbackMethod = "fallbackUpdateRoom")
    public RoomResponse update(Long id, RoomRequest request) {
        Room room = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        HotelDTO hotel = hotelClient.getHotelByCode(request.getCodigoHotel());
        if (hotel == null) {
            throw new RuntimeException("No se puede actualizar: El Hotel especificado no existe.");
        }

        CategoryDTO category = categoryClient.getCategoryByCode(request.getCodigoCategoria());
        if (category == null) {
            throw new RuntimeException("No se puede actualizar: La Categoría especificada no existe.");
        }

        room.setCodigoHabitacion(request.getCodigoHabitacion());
        room.setCodigoHotel(request.getCodigoHotel());
        room.setNroHabitacion(request.getNroHabitacion());
        room.setCodigoCategoria(request.getCodigoCategoria());
        room.setCapacidadMaxima(request.getCapacidadMaxima());

        return mapper.toResponse(repository.save(room));
    }

    public RoomResponse fallbackUpdateRoom(Long id, RoomRequest request, Throwable e) {
        throw new RuntimeException("Error en la validación externa durante la actualización: " + e.getMessage());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Habitación no encontrada");
        }
        repository.deleteById(id);
    }
}