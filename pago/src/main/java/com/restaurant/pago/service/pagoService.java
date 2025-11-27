package com.restaurant.pago.service;

import com.restaurant.pago.model.pagoModel;
import com.restaurant.pago.repository.pagoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class pagoService {

    @Autowired
    private pagoRepositorio pagoRepositorio;

    @Transactional(readOnly = true)
    public List<pagoModel> obtenerPagos() {
        return pagoRepositorio.findAll();
    }

    @Transactional(readOnly = true)
    public pagoModel obtenerPagoPorId(Long id) {
        Optional<pagoModel> opt = pagoRepositorio.findById(id);
        return opt.orElse(null);
    }

    @Transactional
    public pagoModel crearPago(pagoModel datos) {
        // Creamos una nueva entidad para controlar qué campos se guardan
        pagoModel nuevo = new pagoModel();
        nuevo.setMonto(datos.getMonto());
        nuevo.setMetodoPago(datos.getMetodoPago());
        // La fecha de pago siempre es "ahora"
        nuevo.setFechaPago(LocalDateTime.now());

        return pagoRepositorio.save(nuevo);
    }

    @Transactional
    public pagoModel actualizarPago(Long id, pagoModel datos) {
        pagoModel existente = obtenerPagoPorId(id);
        if (existente == null) {
            return null;
        }

        existente.setMonto(datos.getMonto());
        existente.setMetodoPago(datos.getMetodoPago());

        // NO PERMITIMOS QUE CAMBIEN LA FECHA
        // existente.setFechaPago(existente.getFechaPago());

        return pagoRepositorio.save(existente);
    }

    @Transactional
    public void eliminarPago(Long id) {
        pagoRepositorio.deleteById(id);
    }
}
