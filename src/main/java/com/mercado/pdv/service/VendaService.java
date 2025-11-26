package com.mercado.pdv.service;

import org.springframework.stereotype.Service;
import com.mercado.pdv.repository.*;
import com.mercado.pdv.model.*;
import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepo;
    private final ProdutoRepository produtoRepo;

    public VendaService(VendaRepository vendaRepo, ProdutoRepository produtoRepo) {
        this.vendaRepo = vendaRepo;
        this.produtoRepo = produtoRepo;
    }

    public Venda registrarVenda(Venda venda) {

        double total = 0.0;

        for (ItemVenda item : venda.getItens()) {

            // Buscar o produto completo do banco
            Produto produto = produtoRepo.findById(item.getProduto().getId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            // vincular item → venda
            item.setVenda(venda);

            // calcular subtotal
            double subtotal = produto.getPreco() * item.getQuantidade();
            item.setSubtotal(subtotal);

            // acumular no total
            total += subtotal;
        }

        venda.setTotal(total);

        // cascade = ALL → salva venda e itens automaticamente
        return vendaRepo.save(venda);
    }

    public List<Venda> listar() {
        return vendaRepo.findAll();
    }
}
