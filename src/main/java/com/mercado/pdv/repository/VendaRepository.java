package com.mercado.pdv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mercado.pdv.model.Venda;

public interface VendaRepository extends JpaRepository<Venda, Long> {}