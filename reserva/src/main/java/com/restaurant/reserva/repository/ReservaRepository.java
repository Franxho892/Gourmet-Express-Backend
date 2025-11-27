package com.restaurant.reserva.repository;

import com.restaurant.reserva.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByStatus(String status);
    List<Reserva> findByFecha(String fecha);
}

