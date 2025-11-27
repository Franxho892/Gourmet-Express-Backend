package com.cliente.cliente.repository;

import com.cliente.cliente.model.clienteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface clienteRepository extends JpaRepository<clienteModel, Long> {

    // Para buscar por email (útil para login / validar duplicados)
    Optional<clienteModel> findByEmail(String email);
}
