package com.example.catalogo_api.utils;

import com.example.catalogo_api.Produto;
import com.example.catalogo_api.constants.CatalogoConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public class ResponseUtils {
    
    // Método para criar resposta de sucesso com lista
    public static ResponseEntity<List<Produto>> criarRespostaLista(List<Produto> produtos) {
        return ResponseEntity.ok(produtos);
    }
    
    // Método para criar resposta de sucesso com objeto
    public static ResponseEntity<Produto> criarRespostaObjeto(Produto produto) {
        return ResponseEntity.ok(produto);
    }
    
    // Método para criar resposta de criação
    public static ResponseEntity<Produto> criarRespostaCriacao(Produto produto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }
    
    // Método para criar resposta de não encontrado
    public static ResponseEntity<Produto> criarRespostaNaoEncontrado() {
        return ResponseEntity.notFound().build();
    }
    
    // Método para criar resposta de deleção
    public static ResponseEntity<Void> criarRespostaDelecao() {
        return ResponseEntity.noContent().build();
    }
    
    // Método para criar resposta de erro de validação
    public static ResponseEntity<String> criarRespostaErroValidacao() {
        return ResponseEntity.badRequest().body(CatalogoConstants.ERRO_VALIDACAO);
    }
    
    // Método para verificar se produto existe
    public static boolean produtoExiste(Optional<Produto> produto) {
        return produto.isPresent();
    }
}
