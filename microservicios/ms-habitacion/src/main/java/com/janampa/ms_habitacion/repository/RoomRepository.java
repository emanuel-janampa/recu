package com.janampa.ms_habitacion.repository;

import com.janampa.ms_habitacion.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    boolean existsByCodigoHabitacion(String codigoHabitacion);
}