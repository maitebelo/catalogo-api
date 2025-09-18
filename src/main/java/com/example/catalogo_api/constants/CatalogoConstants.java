package com.example.catalogo_api.constants;

public class CatalogoConstants {
    
    // Mensagens de validação
    public static final String NOME_OBRIGATORIO = "Nome é obrigatório";
    public static final String NOME_TAMANHO = "Nome deve ter entre 2 e 100 caracteres";
    public static final String DESCRICAO_OBRIGATORIA = "Descrição é obrigatória";
    public static final String DESCRICAO_TAMANHO = "Descrição deve ter no máximo 500 caracteres";
    public static final String PRECO_OBRIGATORIO = "Preço é obrigatório";
    public static final String PRECO_POSITIVO = "Preço deve ser positivo";
    public static final String QUANTIDADE_OBRIGATORIA = "Quantidade é obrigatória";
    public static final String QUANTIDADE_POSITIVA = "Quantidade deve ser positiva";
    
    // Mensagens de erro
    public static final String PRODUTO_NAO_ENCONTRADO = "Produto não encontrado";
    public static final String ERRO_VALIDACAO = "Erro de validação nos dados fornecidos";
    public static final String ERRO_INTERNO = "Erro interno do servidor";
    
    // Configurações de tamanho
    public static final int NOME_MIN_LENGTH = 2;
    public static final int NOME_MAX_LENGTH = 100;
    public static final int DESCRICAO_MAX_LENGTH = 500;
    
    // Endpoints
    public static final String API_BASE_PATH = "/api/produtos";
    public static final String ID_PATH_VARIABLE = "/{id}";
    
    // Headers
    public static final String CONTENT_TYPE_JSON = "application/json";
    public static final String CORS_ALLOW_ORIGIN = "*";
}
