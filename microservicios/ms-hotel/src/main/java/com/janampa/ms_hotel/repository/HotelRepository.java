package com.janampa.ms_hotel.repository;

import com.janampa.ms_hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    Optional<Hotel> findByCodigoHotel(String codigoHotel);
    boolean existsByCodigoHotel(String codigoHotel);
}