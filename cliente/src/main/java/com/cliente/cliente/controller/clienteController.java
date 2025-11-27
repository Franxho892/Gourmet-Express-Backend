package com.cliente.cliente.controller;

import com.cliente.cliente.model.clienteModel;
import com.cliente.cliente.service.clienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class clienteController {

    @Autowired
    private clienteService clienteService;

    // ============================
    // GET - LISTAR TODOS LOS CLIENTES
    // ============================
    @Operation(
            summary = "Listar usuarios",
            description = "Obtiene la lista completa de usuarios registrados en la base de datos."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    @GetMapping
    public List<clienteModel> getAllClientes() {
        return clienteService.listarClientes();
    }

    // ============================
    // POST - REGISTRAR CLIENTE
    // ============================
    @Operation(
            summary = "Registrar usuario",
            description = "Crea un nuevo usuario con nombre, email, contraseña y rol."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno al crear usuario")
    })
    @PostMapping
    public ResponseEntity<?> crearCliente(@RequestBody clienteModel cliente) {
        try {
            clienteModel creado = clienteService.crearCliente(cliente);
            return new ResponseEntity<>(creado, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error al crear cliente", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ============================
    // POST - LOGIN (VERSIÓN SIMPLE)
    // ============================
    @Operation(
            summary = "Login de usuario",
            description = "Valida las credenciales (email y contraseña) y devuelve el usuario si coincide."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login exitoso"),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas")
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        Optional<clienteModel> clienteOpt = clienteService.login(email, password);
        if (clienteOpt.isPresent()) {
            return new ResponseEntity<>(clienteOpt.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Credenciales inválidas", HttpStatus.UNAUTHORIZED);
        }
    }

    // ============================
    // PUT - ACTUALIZAR CLIENTE POR ID
    // ============================
    @Operation(
            summary = "Actualizar usuario",
            description = "Actualiza los datos de un usuario existente por su ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCliente(
            @PathVariable Long id,
            @RequestBody clienteModel datosActualizados
    ) {
        Optional<clienteModel> actualizadoOpt = clienteService.actualizarCliente(id, datosActualizados);
        if (actualizadoOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Usuario no encontrado");
        }
        return ResponseEntity.ok(actualizadoOpt.get());
    }

    // ============================
    // DELETE - ELIMINAR CLIENTE POR ID
    // ============================
    @Operation(
            summary = "Eliminar usuario",
            description = "Elimina un usuario de la base de datos según su ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Usuario eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCliente(@PathVariable Long id) {
        boolean eliminado = clienteService.eliminarCliente(id);
        if (!eliminado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Usuario no encontrado");
        }
        return ResponseEntity.noContent().build();
    }
}
