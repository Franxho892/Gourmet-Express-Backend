package com.restaurant.pago.repository;

import com.restaurant.pago.model.pagoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface pagoRepositorio extends JpaRepository<pagoModel, Long> {
} 
