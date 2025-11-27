package com.restaurant.reserva.service;

import com.restaurant.reserva.model.Reserva;
import com.restaurant.reserva.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {
    
    @Autowired
    private ReservaRepository reservaRepository;
    
    @Transactional
    public Reserva crearReserva(Reserva reserva) {
        // Establecer status por defecto como "PENDIENTE" si no se envía o está vacío
        if (reserva.getStatus() == null || reserva.getStatus().isEmpty()) {
            reserva.setStatus("PENDIENTE");
        }
        
        Reserva nuevaReserva = reservaRepository.save(reserva);
        reservaRepository.flush(); // Forzar el flush inmediato
        return nuevaReserva;
    }
    
    public List<Reserva> obtenerTodasLasReservas() {
        return reservaRepository.findAll();
    }
    
    public Optional<Reserva> obtenerReservaPorId(Long id) {
        return reservaRepository.findById(id);
    }
    
    public List<Reserva> obtenerReservasPorStatus(String status) {
        return reservaRepository.findByStatus(status);
    }
    
    public List<Reserva> obtenerReservasPorFecha(String fecha) {
        return reservaRepository.findByFecha(fecha);
    }
    
    @Transactional
    public Reserva actualizarReserva(Long id, Reserva reserva) {
        Optional<Reserva> reservaExistente = reservaRepository.findById(id);
        if (reservaExistente.isPresent()) {
            Reserva reservaActualizada = reservaExistente.get();
            reservaActualizada.setFecha(reserva.getFecha());
            reservaActualizada.setHora(reserva.getHora());
            reservaActualizada.setPersonas(reserva.getPersonas());
            reservaActualizada.setNombre(reserva.getNombre());
            reservaActualizada.setTelefono(reserva.getTelefono());
            reservaActualizada.setStatus(reserva.getStatus());
            return reservaRepository.save(reservaActualizada);
        }
        return null;
    }
    
    @Transactional
    public void eliminarReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}

