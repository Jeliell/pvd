package com.mercado.pdv.service;

import org.springframework.stereotype.Service;
import com.mercado.pdv.repository.ProdutoRepository;
import com.mercado.pdv.model.Produto;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Produto salvar(Produto p) {
        return repository.save(p);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}