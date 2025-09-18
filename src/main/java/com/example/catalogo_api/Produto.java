package com.example.catalogo_api;

import com.example.catalogo_api.constants.CatalogoConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class Produto {
    
    private Long id;
    
    @NotBlank(message = CatalogoConstants.NOME_OBRIGATORIO)
    @Size(min = CatalogoConstants.NOME_MIN_LENGTH, max = CatalogoConstants.NOME_MAX_LENGTH, message = CatalogoConstants.NOME_TAMANHO)
    private String nome;
    
    @NotBlank(message = CatalogoConstants.DESCRICAO_OBRIGATORIA)
    @Size(max = CatalogoConstants.DESCRICAO_MAX_LENGTH, message = CatalogoConstants.DESCRICAO_TAMANHO)
    private String descricao;
    
    @NotNull(message = CatalogoConstants.PRECO_OBRIGATORIO)
    @Positive(message = CatalogoConstants.PRECO_POSITIVO)
    private Double preco;
    
    @NotNull(message = CatalogoConstants.QUANTIDADE_OBRIGATORIA)
    @Positive(message = CatalogoConstants.QUANTIDADE_POSITIVA)
    private Integer quantidade;
    
    // Construtores
    public Produto() {}
    
    public Produto(Long id, String nome, String descricao, Double preco, Integer quantidade) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public Double getPreco() {
        return preco;
    }
    
    public void setPreco(Double preco) {
        this.preco = preco;
    }
    
    public Integer getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
