package com.restaurant.pago.controller;

import com.restaurant.pago.model.pagoModel;
import com.restaurant.pago.service.pagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
@CrossOrigin(origins = "*")
public class pagoController {

    @Autowired
    private pagoService pagoService;

    // GET: listar todos los pagos
    @GetMapping
    public ResponseEntity<List<pagoModel>> listarPagos() {
        List<pagoModel> pagos = pagoService.obtenerPagos();
        return ResponseEntity.ok(pagos);
    }

    // GET: obtener un pago por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPagoPorId(@PathVariable Long id) {
        pagoModel pago = pagoService.obtenerPagoPorId(id);
        if (pago == null) {
            return new ResponseEntity<>("Pago no encontrado", HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(pago);
    }

    // POST: crear un nuevo pago
    @PostMapping
    public ResponseEntity<pagoModel> crearPago(@RequestBody pagoModel datos) {
        if (datos.getMonto() == null || datos.getMonto() <= 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (datos.getMetodoPago() == null || datos.getMetodoPago().isBlank()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        pagoModel creado = pagoService.crearPago(datos);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    // PUT: actualizar monto y método de pago
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPago(@PathVariable Long id,
                                            @RequestBody pagoModel datos) {
        pagoModel actualizado = pagoService.actualizarPago(id, datos);
        if (actualizado == null) {
            return new ResponseEntity<>("Pago no encontrado", HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(actualizado);
    }

    // DELETE: eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarPago(@PathVariable Long id) {
        pagoModel pago = pagoService.obtenerPagoPorId(id);
        if (pago == null) {
            return new ResponseEntity<>("Pago no encontrado", HttpStatus.NOT_FOUND);
        }

        pagoService.eliminarPago(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
