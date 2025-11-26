package com.mercado.pdv.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.mercado.pdv.service.*;

@Controller
public class AdminController {

    private final ProdutoService produtoService;
    private final VendaService vendaService;

    public AdminController(ProdutoService produtoService, VendaService vendaService) {
        this.produtoService = produtoService;
        this.vendaService = vendaService;
    }

    @GetMapping("/admin/produtos")
    public String produtos(Model model) {
        model.addAttribute("produtos", produtoService.listar());
        return "produtos";
    }

    @GetMapping("/admin/vendas")
    public String vendas(Model model) {
        model.addAttribute("vendas", vendaService.listar());
        return "vendas";
    }
}