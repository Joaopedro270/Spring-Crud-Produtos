package com.joao.spring_crud_produtos.controller;

import com.joao.spring_crud_produtos.model.Produto;
import com.joao.spring_crud_produtos.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @PostMapping
    public Produto adicionarProduto(@RequestBody Produto produto) {
        return service.adicionarProduto(produto);
    }

    @GetMapping
    public List<Produto> listarProduto() {
        return service.listarProduto();
    }

    @GetMapping("/{id}")
    public Produto listarProdutoPorId(@PathVariable Long id) {
        return service.listarProdutoPorId(id);
    }

    @PutMapping("/{id}")
    public Produto atualizarProduto(@PathVariable Long id, @RequestBody Produto produtoAtualizado) {
        return service.atualizarProduto(id, produtoAtualizado);
    }

    @DeleteMapping("/{id}")
    public void deletarProduto(@PathVariable Long id) {
        service.deletarProduto(id);
    }
}
