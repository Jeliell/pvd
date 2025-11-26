package com.mercado.pdv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mercado.pdv.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}