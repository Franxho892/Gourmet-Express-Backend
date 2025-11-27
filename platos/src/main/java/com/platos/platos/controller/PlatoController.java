package com.platos.platos.controller;

import com.platos.platos.model.Plato;
import com.platos.platos.repository.PlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@RestController
@RequestMapping("/platos")
@CrossOrigin(origins = "*")
public class PlatoController {

    private static final Logger logger = Logger.getLogger(PlatoController.class.getName());

    @Autowired
    private PlatoRepository platoRepository;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Servidor funcionando correctamente");
    }

    @GetMapping
    public List<Plato> getAllPlatos() {
        return platoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plato> getPlatoById(@PathVariable Integer id) {
        Optional<Plato> plato = platoRepository.findById(id);
        if (plato.isPresent()) {
            return ResponseEntity.ok(plato.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Transactional
    public ResponseEntity<?> createPlato(@RequestBody Plato plato) {
        try {
            logger.info("Intentando crear plato: " + plato.getNombre());

            // Validar que los campos requeridos no sean nulos
            if (plato.getNombre() == null || plato.getNombre().trim().isEmpty()) {
                logger.warning("Validación fallida: nombre vacío");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("El nombre del plato es requerido");
            }
            if (plato.getPrecio() == null || plato.getPrecio() <= 0) {
                logger.warning("Validación fallida: precio inválido");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("El precio debe ser mayor a 0");
            }

            // Si enabled no viene, establecerlo por defecto
            if (plato.getEnabled() == null) {
                plato.setEnabled(true);
            }

            logger.info("Guardando plato en base de datos...");
            Plato savedPlato = platoRepository.save(plato);
            logger.info("Plato guardado, ID: " + savedPlato.getId());

            // Forzar flush para asegurar que se persista inmediatamente
            platoRepository.flush();
            logger.info("Flush completado, plato persistido con ID: " + savedPlato.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(savedPlato);
        } catch (Exception e) {
            logger.severe("Error al crear el plato: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al crear el plato: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Plato> updatePlato(@PathVariable Integer id, @RequestBody Plato platoDetails) {
        Optional<Plato> optionalPlato = platoRepository.findById(id);
        if (optionalPlato.isPresent()) {
            Plato plato = optionalPlato.get();
            plato.setNombre(platoDetails.getNombre());
            plato.setPrecio(platoDetails.getPrecio());
            plato.setImageUri(platoDetails.getImageUri()); // 👈 ahora sí se actualiza la imagen
            plato.setEnabled(platoDetails.getEnabled());
            Plato updatedPlato = platoRepository.save(plato);
            platoRepository.flush();
            return ResponseEntity.ok(updatedPlato);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletePlato(@PathVariable Integer id) {
        if (platoRepository.existsById(id)) {
            platoRepository.deleteById(id);
            platoRepository.flush();
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
