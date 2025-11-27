package com.restaurant.reserva.controller;

import com.restaurant.reserva.model.Reserva;
import com.restaurant.reserva.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // GET - todas las reservas
    @GetMapping
    public ResponseEntity<List<Reserva>> getAllReservas() {
        return ResponseEntity.ok(reservaService.obtenerTodasLasReservas());
    }

    // GET - reserva por ID
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> getReservaById(@PathVariable Long id) {
        return reservaService.obtenerReservaPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET - reservas por status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Reserva>> getReservasByStatus(@PathVariable String status) {
        return ResponseEntity.ok(reservaService.obtenerReservasPorStatus(status));
    }

    // GET - reservas por fecha
    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<Reserva>> getReservasByFecha(@PathVariable String fecha) {
        return ResponseEntity.ok(reservaService.obtenerReservasPorFecha(fecha));
    }

    // POST - crear reserva
    @PostMapping
    public ResponseEntity<?> createReserva(@RequestBody Reserva reserva) {
        if (reserva.getFecha() == null || reserva.getFecha().isEmpty() ||
                reserva.getHora() == null || reserva.getHora().isEmpty() ||
                reserva.getPersonas() == null ||
                reserva.getNombre() == null || reserva.getNombre().isEmpty() ||
                reserva.getTelefono() == null || reserva.getTelefono().isEmpty()) {

            return ResponseEntity.badRequest().body("Faltan campos obligatorios");
        }

        Reserva nuevaReserva = reservaService.crearReserva(reserva);
        return new ResponseEntity<>(nuevaReserva, HttpStatus.CREATED);
    }

    // PUT - actualizar reserva
    @PutMapping("/{id}")
    public ResponseEntity<?> updateReserva(@PathVariable Long id, @RequestBody Reserva reserva) {
        Reserva actualizada = reservaService.actualizarReserva(id, reserva);
        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizada);
    }

    // DELETE - eliminar reserva
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReserva(@PathVariable Long id) {
        reservaService.eliminarReserva(id);
        return ResponseEntity.noContent().build();
    }
}
