package com.cliente.cliente.controller;

import com.cliente.cliente.dto.LoginRequest;
import com.cliente.cliente.dto.AuthResponse;
import com.cliente.cliente.model.clienteModel;
import com.cliente.cliente.security.JwtService;
import com.cliente.cliente.service.clienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private clienteService clienteService;

    @Autowired
    private JwtService jwtService;

    // ============================
    // REGISTRO DE USUARIO
    // ============================
    @Operation(
            summary = "Registrar usuario",
            description = "Crea un nuevo usuario. Si no se especifica rol, se asigna USER por defecto."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario registrado correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno al crear el usuario")
    })
    @PostMapping("/register")
    public ResponseEntity<clienteModel> register(@RequestBody clienteModel nuevo) {

        if (nuevo.getRol() == null || nuevo.getRol().isEmpty()) {
            nuevo.setRol("USER");
        }

        clienteModel creado = clienteService.crearCliente(nuevo);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    // ============================
    // LOGIN CON JWT
    // ============================
    @Operation(
            summary = "Login de usuario",
            description = "Valida email y contraseña. Devuelve un JWT junto con datos del usuario."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login exitoso, token generado"),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas")
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Optional<clienteModel> clienteOpt = clienteService.login(
                request.getEmail(),
                request.getPassword()
        );

        if (clienteOpt.isEmpty()) {
            return new ResponseEntity<>("Credenciales inválidas", HttpStatus.UNAUTHORIZED);
        }

        clienteModel cliente = clienteOpt.get();

        // Generar JWT real
        String token = jwtService.generarToken(cliente);

        AuthResponse resp = new AuthResponse(
                token,
                cliente.getNombre(),
                cliente.getEmail(),
                cliente.getRol()
        );

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }
}
