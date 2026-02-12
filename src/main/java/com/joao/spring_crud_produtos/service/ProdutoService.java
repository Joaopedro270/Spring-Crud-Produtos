package com.joao.spring_crud_produtos.service;

import com.joao.spring_crud_produtos.model.Produto;
import com.joao.spring_crud_produtos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public Produto adicionarProduto(Produto produto) {
        return repository.save(produto);
    }

    public List<Produto> listarProduto() {
        return repository.findAll();
    }

    public Produto listarProdutoPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Não foi encontrado o produto com id: " + id));
    }

    public Produto atualizarProduto(Long id, Produto produtoAtualizado) {
        Produto produto = listarProdutoPorId(id);

        produto.setNome(produtoAtualizado.getNome());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setQuantidade(produtoAtualizado.getQuantidade());

        return repository.save(produto);
    }

    public void deletarProduto(Long id) {
        repository.deleteById(id);
    }
}
