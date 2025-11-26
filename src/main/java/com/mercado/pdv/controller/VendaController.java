package com.mercado.pdv.controller;

import org.springframework.web.bind.annotation.*;
import com.mercado.pdv.model.Venda;
import com.mercado.pdv.service.VendaService;
import java.util.List;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    private final VendaService service;

    public VendaController(VendaService service) {
        this.service = service;
    }

    @PostMapping
    public Venda registrar(@RequestBody Venda venda) {
        return service.registrarVenda(venda);
    }

    @GetMapping
    public List<Venda> listar() {
        return service.listar();
    }
}