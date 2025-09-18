package com.example.catalogo_api;

import com.example.catalogo_api.config.CatalogoConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/info")
public class InfoController {
    
    @Autowired
    private CatalogoConfig catalogoConfig;
    
    @GetMapping
    public ResponseEntity<Map<String, String>> obterInformacoes() {
        Map<String, String> info = new HashMap<>();
        info.put("nome", catalogoConfig.getNomeAplicacao());
        info.put("versao", catalogoConfig.getVersao());
        info.put("descricao", catalogoConfig.getDescricao());
        info.put("status", "Ativo");
        
        return ResponseEntity.ok(info);
    }
}
