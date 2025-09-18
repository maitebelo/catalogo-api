package com.example.catalogo_api;

import com.example.catalogo_api.constants.CatalogoConstants;
import com.example.catalogo_api.utils.ResponseUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(CatalogoConstants.API_BASE_PATH)
@CrossOrigin(origins = CatalogoConstants.CORS_ALLOW_ORIGIN)
public class ProdutoController {
    
    @Autowired
    private ProdutoService produtoService;
    
    // GET /api/produtos - Listar todos os produtos
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<Produto>> listarTodos() {
        List<Produto> produtos = produtoService.listarTodos();
        return ResponseUtils.criarRespostaLista(produtos);
    }
    
    // GET /api/produtos/{id} - Buscar produto por ID
    @RequestMapping(value = CatalogoConstants.ID_PATH_VARIABLE, method = RequestMethod.GET)
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Optional<Produto> produto = produtoService.buscarPorId(id);
        
        if (ResponseUtils.produtoExiste(produto)) {
            return ResponseUtils.criarRespostaObjeto(produto.get());
        } else {
            return ResponseUtils.criarRespostaNaoEncontrado();
        }
    }
    
    // POST /api/produtos - Criar novo produto
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        try {
            Produto produtoCriado = produtoService.criar(produto);
            return ResponseUtils.criarRespostaCriacao(produtoCriado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // PUT /api/produtos/{id} - Atualizar produto existente
    @RequestMapping(value = CatalogoConstants.ID_PATH_VARIABLE, method = RequestMethod.PUT)
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto produto) {
        Optional<Produto> produtoAtualizado = produtoService.atualizar(id, produto);
        
        if (ResponseUtils.produtoExiste(produtoAtualizado)) {
            return ResponseUtils.criarRespostaObjeto(produtoAtualizado.get());
        } else {
            return ResponseUtils.criarRespostaNaoEncontrado();
        }
    }
    
    // DELETE /api/produtos/{id} - Deletar produto
    @RequestMapping(value = CatalogoConstants.ID_PATH_VARIABLE, method = RequestMethod.DELETE)
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = produtoService.deletar(id);
        
        if (deletado) {
            return ResponseUtils.criarRespostaDelecao();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
