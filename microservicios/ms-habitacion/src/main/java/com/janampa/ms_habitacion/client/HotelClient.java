package com.janampa.ms_habitacion.client;

import com.janampa.ms_habitacion.dto.external.HotelDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-hotel")
public interface HotelClient {

    @GetMapping("/api/hotels/code/{code}")
    HotelDTO getHotelByCode(@PathVariable("code") String code);
}