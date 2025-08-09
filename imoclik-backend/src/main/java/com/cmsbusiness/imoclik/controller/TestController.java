package com.cmsbusiness.imoclik.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {

    @GetMapping("/usuarios")
    public List<Map<String, Object>> getTestUsuarios() {
        List<Map<String, Object>> usuarios = new ArrayList<>();
        
        Map<String, Object> usuario1 = new HashMap<>();
        usuario1.put("id", 1);
        usuario1.put("nome", "João Silva");
        usuario1.put("email", "joao@teste.com");
        usuario1.put("tipoUsuario", "PROPRIETARIO");
        usuarios.add(usuario1);
        
        Map<String, Object> usuario2 = new HashMap<>();
        usuario2.put("id", 2);
        usuario2.put("nome", "Maria Santos");
        usuario2.put("email", "maria@teste.com");
        usuario2.put("tipoUsuario", "LOCATARIO");
        usuarios.add(usuario2);
        
        return usuarios;
    }

    @GetMapping("/imoveis")
    public List<Map<String, Object>> getTestImoveis() {
        List<Map<String, Object>> imoveis = new ArrayList<>();
        
        Map<String, Object> imovel1 = new HashMap<>();
        imovel1.put("id", 1);
        imovel1.put("titulo", "Casa Moderna no Centro");
        imovel1.put("tipoImovel", "CASA");
        imovel1.put("cidade", "São Paulo");
        imovel1.put("estado", "SP");
        imovel1.put("numQuartos", 3);
        imovel1.put("numBanheiros", 2);
        imovel1.put("areaM2", 120.5);
        imovel1.put("precoAluguel", 2500.00);
        imovel1.put("status", "DISPONIVEL");
        imovel1.put("aceitaPets", true);
        imovel1.put("mobiliado", false);
        imoveis.add(imovel1);
        
        Map<String, Object> imovel2 = new HashMap<>();
        imovel2.put("id", 2);
        imovel2.put("titulo", "Apartamento Luxuoso");
        imovel2.put("tipoImovel", "APARTAMENTO");
        imovel2.put("cidade", "Rio de Janeiro");
        imovel2.put("estado", "RJ");
        imovel2.put("numQuartos", 2);
        imovel2.put("numBanheiros", 1);
        imovel2.put("areaM2", 80.0);
        imovel2.put("precoAluguel", 3200.00);
        imovel2.put("status", "DISPONIVEL");
        imovel2.put("aceitaPets", false);
        imovel2.put("mobiliado", true);
        imoveis.add(imovel2);
        
        Map<String, Object> imovel3 = new HashMap<>();
        imovel3.put("id", 3);
        imovel3.put("titulo", "Casa de Campo");
        imovel3.put("tipoImovel", "CASA");
        imovel3.put("cidade", "Campinas");
        imovel3.put("estado", "SP");
        imovel3.put("numQuartos", 4);
        imovel3.put("numBanheiros", 3);
        imovel3.put("areaM2", 200.0);
        imovel3.put("precoVenda", 450000.00);
        imovel3.put("status", "DISPONIVEL");
        imovel3.put("aceitaPets", true);
        imovel3.put("mobiliado", false);
        imoveis.add(imovel3);
        
        return imoveis;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "Backend Imoclik funcionando!");
        return response;
    }
}

