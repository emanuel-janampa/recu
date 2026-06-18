package com.janampa.ms_hotel.controller;

import com.janampa.ms_hotel.dto.HotelRequest;
import com.janampa.ms_hotel.dto.HotelResponse;
import com.janampa.ms_hotel.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HotelResponse create(@Valid @RequestBody HotelRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<HotelResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public HotelResponse getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public HotelResponse update(
            @PathVariable("id") Long id, 
            @Valid @RequestBody HotelRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
    
    @GetMapping("/code/{code}")
    public HotelResponse getByCodigo(@PathVariable("code") String code) {
        return service.getByCodigo(code);
    }
}