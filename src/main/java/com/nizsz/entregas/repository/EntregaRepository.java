package com.nizsz.entregas.repository;

import com.nizsz.entregas.model.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {
}