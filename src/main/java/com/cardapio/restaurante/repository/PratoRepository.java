package com.cardapio.restaurante.repository;

import com.cardapio.restaurante.model.Prato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PratoRepository extends JpaRepository<Prato, Long> {}