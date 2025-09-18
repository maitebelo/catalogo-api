package com.example.catalogo_api;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProdutoService {
    
    private final List<Produto> produtos = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);
    
    // Inicializar com alguns produtos de exemplo
    public ProdutoService() {
        produtos.add(new Produto(contador.getAndIncrement(), "Notebook", "Notebook para trabalho", 2500.00, 10));
        produtos.add(new Produto(contador.getAndIncrement(), "Mouse", "Mouse sem fio", 50.00, 25));
        produtos.add(new Produto(contador.getAndIncrement(), "Teclado", "Teclado mecânico", 150.00, 15));
    }
    
    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos);
    }
    
    public Optional<Produto> buscarPorId(Long id) {
        return produtos.stream()
                .filter(produto -> produto.getId().equals(id))
                .findFirst();
    }
    
    public Produto criar(Produto produto) {
        produto.setId(contador.getAndIncrement());
        produtos.add(produto);
        return produto;
    }
    
    public Optional<Produto> atualizar(Long id, Produto produtoAtualizado) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId().equals(id)) {
                produtoAtualizado.setId(id);
                produtos.set(i, produtoAtualizado);
                return Optional.of(produtoAtualizado);
            }
        }
        return Optional.empty();
    }
    
    public boolean deletar(Long id) {
        return produtos.removeIf(produto -> produto.getId().equals(id));
    }
}
