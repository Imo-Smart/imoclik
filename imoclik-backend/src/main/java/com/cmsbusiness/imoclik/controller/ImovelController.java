package com.cmsbusiness.imoclik.controller;

import com.cmsbusiness.imoclik.model.Imovel;
import com.cmsbusiness.imoclik.service.ImovelServiceSimplificado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/imoveis")
@CrossOrigin(origins = "*")
public class ImovelController {

    @Autowired
    private ImovelServiceSimplificado imovelService;

    @GetMapping
    public ResponseEntity<List<Imovel>> listarTodos() {
        try {
            List<Imovel> imoveis = imovelService.listarTodos();
            return ResponseEntity.ok(imoveis);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Imovel> buscarPorId(@PathVariable Long id) {
        try {
            Optional<Imovel> imovel = imovelService.buscarPorId(id);
            return imovel.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Imovel>> buscarPorTipo(@PathVariable String tipo) {
        try {
            List<Imovel> imoveis = imovelService.buscarPorTipo(tipo);
            return ResponseEntity.ok(imoveis);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/cidade/{cidade}")
    public ResponseEntity<List<Imovel>> buscarPorCidade(@PathVariable String cidade) {
        try {
            List<Imovel> imoveis = imovelService.buscarPorCidade(cidade);
            return ResponseEntity.ok(imoveis);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Imovel>> buscarPorEstado(@PathVariable String estado) {
        try {
            List<Imovel> imoveis = imovelService.buscarPorEstado(estado);
            return ResponseEntity.ok(imoveis);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/preco")
    public ResponseEntity<List<Imovel>> buscarPorFaixaPreco(
            @RequestParam(required = false) BigDecimal precoMin,
            @RequestParam(required = false) BigDecimal precoMax) {
        try {
            List<Imovel> imoveis = imovelService.buscarPorFaixaPreco(precoMin, precoMax);
            return ResponseEntity.ok(imoveis);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<Imovel>> buscarDisponiveis() {
        try {
            List<Imovel> imoveis = imovelService.buscarDisponiveis();
            return ResponseEntity.ok(imoveis);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Imovel>> buscarPorCaracteristicas(
            @RequestParam(required = false) Integer minQuartos,
            @RequestParam(required = false) Integer minBanheiros,
            @RequestParam(required = false) Double minArea,
            @RequestParam(required = false) Boolean aceitaPets) {
        try {
            List<Imovel> imoveis = imovelService.buscarPorCaracteristicas(
                minQuartos, minBanheiros, minArea, aceitaPets);
            return ResponseEntity.ok(imoveis);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/proprietario/{proprietarioId}")
    public ResponseEntity<List<Imovel>> buscarPorProprietario(@PathVariable Long proprietarioId) {
        try {
            List<Imovel> imoveis = imovelService.buscarPorProprietario(proprietarioId);
            return ResponseEntity.ok(imoveis);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Imovel imovel) {
        try {
            Imovel novoImovel = imovelService.criarImovel(imovel);
            return ResponseEntity.status(HttpStatus.CREATED).body(novoImovel);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(new ErrorResponse("Erro interno do servidor"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Imovel imovel) {
        try {
            Imovel imovelAtualizado = imovelService.atualizarImovel(id, imovel);
            return ResponseEntity.ok(imovelAtualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(new ErrorResponse("Erro interno do servidor"));
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> atualizarStatus(@PathVariable Long id, @RequestBody StatusRequest statusRequest) {
        try {
            Imovel imovelAtualizado = imovelService.atualizarStatus(id, statusRequest.getStatus());
            return ResponseEntity.ok(imovelAtualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(new ErrorResponse("Erro interno do servidor"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        try {
            imovelService.deletarImovel(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(new ErrorResponse("Erro interno do servidor"));
        }
    }

    // Classes auxiliares para requests e responses
    public static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public static class StatusRequest {
        private String status;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}

