# Catálogo API - Spring Boot REST

Uma API REST simples para gerenciar um catálogo de produtos, implementada com Spring Boot.

## Funcionalidades

- **CRUD completo** para produtos
- **Validação de dados** com mensagens de erro personalizadas
- **Códigos de status HTTP** apropriados para cada operação
- **Tratamento de erros** global
- **Autoconfiguração** para refatoração e eliminação de repetição de código
- **Configuração centralizada** via properties

## Endpoints da API

### Listar todos os produtos
```
GET /api/produtos
```
**Status:** 200 OK

### Buscar produto por ID
```
GET /api/produtos/{id}
```
**Status:** 200 OK (encontrado) ou 404 Not Found (não encontrado)

### Criar novo produto
```
POST /api/produtos
Content-Type: application/json

{
  "nome": "Nome do produto",
  "descricao": "Descrição do produto",
  "preco": 99.99,
  "quantidade": 10
}
```
**Status:** 201 Created (criado) ou 400 Bad Request (dados inválidos)

### Atualizar produto
```
PUT /api/produtos/{id}
Content-Type: application/json

{
  "nome": "Nome atualizado",
  "descricao": "Descrição atualizada",
  "preco": 149.99,
  "quantidade": 5
}
```
**Status:** 200 OK (atualizado) ou 404 Not Found (não encontrado)

### Deletar produto
```
DELETE /api/produtos/{id}
```
**Status:** 204 No Content (deletado) ou 404 Not Found (não encontrado)

### Informações da aplicação
```
GET /api/info
```
**Status:** 200 OK - Retorna informações da aplicação (nome, versão, descrição)

## Como executar

1. Certifique-se de ter o Java 17 instalado
2. Execute o comando:
```bash
./mvnw spring-boot:run
```

3. A API estará disponível em: `http://localhost:8080`

## Validações

- **Nome:** obrigatório, entre 2 e 100 caracteres
- **Descrição:** obrigatória, máximo 500 caracteres
- **Preço:** obrigatório, deve ser positivo
- **Quantidade:** obrigatória, deve ser positiva

## Códigos de Status HTTP Utilizados

- **200 OK:** Operação bem-sucedida (GET, PUT)
- **201 Created:** Recurso criado com sucesso (POST)
- **204 No Content:** Recurso deletado com sucesso (DELETE)
- **400 Bad Request:** Dados inválidos ou erro na requisição
- **404 Not Found:** Recurso não encontrado

## Autoconfiguração e Refatoração

Este projeto implementa **autoconfiguração do Spring Boot** para eliminar repetição de código:

### Componentes de Autoconfiguração:
- **`CatalogoConfig`**: Configurações centralizadas com `@ConfigurationProperties`
- **`CatalogoConstants`**: Constantes centralizadas para mensagens e configurações
- **`ResponseUtils`**: Utilitários para padronizar respostas HTTP
- **`application.properties`**: Configurações externas da aplicação

### Benefícios:
- ✅ Eliminação de código repetitivo
- ✅ Configurações centralizadas e reutilizáveis
- ✅ Facilidade de manutenção
- ✅ Padronização de respostas
- ✅ Configuração externa via properties

Para mais detalhes, consulte o arquivo `AUTOCONFIGURACAO.md`.
