package com.cliente.cliente.service;

import com.cliente.cliente.model.clienteModel;
import com.cliente.cliente.repository.clienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class clienteService {

    @Autowired
    private clienteRepository clienteRepository;

    public List<clienteModel> listarClientes() {
        return clienteRepository.findAll();
    }

    public clienteModel crearCliente(clienteModel cliente) {
        // aquí podrías validar si ya existe el email antes de guardar
        return clienteRepository.save(cliente);
    }

    public Optional<clienteModel> buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    public Optional<clienteModel> login(String email, String password) {
        return clienteRepository.findByEmail(email)
                .filter(c -> c.getPassword().equals(password));
    }

    public Optional<clienteModel> findByEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    // ============================
    // NUEVO: OBTENER CLIENTE POR ID
    // ============================
    public Optional<clienteModel> obtenerPorId(Long id) {
        return clienteRepository.findById(id);
    }

    // ============================
    // NUEVO: ACTUALIZAR CLIENTE
    // ============================
    public Optional<clienteModel> actualizarCliente(Long id, clienteModel datos) {
        return clienteRepository.findById(id)
                .map(c -> {
                    c.setNombre(datos.getNombre());
                    c.setEmail(datos.getEmail());
                    c.setPassword(datos.getPassword());
                    c.setRol(datos.getRol());
                    return clienteRepository.save(c);
                });
    }

    // ============================
    // NUEVO: ELIMINAR CLIENTE
    // ============================
    public boolean eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            return false;
        }
        clienteRepository.deleteById(id);
        return true;
    }
}
