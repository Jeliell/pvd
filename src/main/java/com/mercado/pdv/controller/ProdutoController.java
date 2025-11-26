package com.mercado.pdv.controller;

import org.springframework.web.bind.annotation.*;
import com.mercado.pdv.model.Produto;
import com.mercado.pdv.service.ProdutoService;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Produto> listar() {
        return service.listar();
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto p) {
        return service.salvar(p);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}