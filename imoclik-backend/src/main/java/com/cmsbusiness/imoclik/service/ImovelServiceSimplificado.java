package com.cmsbusiness.imoclik.service;

import com.cmsbusiness.imoclik.model.Imovel;
import com.cmsbusiness.imoclik.repository.ImovelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service("imovelService")
@Transactional
public class ImovelServiceSimplificado {

    @Autowired
    private ImovelRepository imovelRepository;

    public List<Imovel> listarTodos() {
        return imovelRepository.findAll();
    }

    public Optional<Imovel> buscarPorId(Long id) {
        return imovelRepository.findById(id);
    }

    public List<Imovel> buscarPorTipo(String tipoImovel) {
        try {
            Imovel.TipoImovel tipo = Imovel.TipoImovel.valueOf(tipoImovel.toUpperCase());
            return imovelRepository.findByTipoImovel(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de imóvel inválido: " + tipoImovel);
        }
    }

    public List<Imovel> buscarPorCidade(String cidade) {
        if (cidade == null || cidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Cidade não pode ser vazia");
        }
        return imovelRepository.findByCidadeIgnoreCase(cidade.trim());
    }

    public List<Imovel> buscarPorEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Estado não pode ser vazio");
        }
        return imovelRepository.findByEstadoIgnoreCase(estado.trim().toUpperCase());
    }

    public List<Imovel> buscarPorFaixaPreco(BigDecimal precoMin, BigDecimal precoMax) {
        if (precoMin != null && precoMax != null && precoMin.compareTo(precoMax) > 0) {
            throw new IllegalArgumentException("Preço mínimo não pode ser maior que o máximo");
        }
        return imovelRepository.findByPrecoAluguelBetween(precoMin, precoMax);
    }

    public List<Imovel> buscarDisponiveis() {
        return imovelRepository.findByStatus(Imovel.StatusImovel.DISPONIVEL);
    }

    public List<Imovel> buscarPorCaracteristicas(Integer minQuartos, Integer minBanheiros, 
                                                 Double minArea, Boolean aceitaPets) {
        // Implementação simplificada - buscar todos e filtrar
        List<Imovel> todosImoveis = imovelRepository.findAll();
        return todosImoveis.stream()
            .filter(imovel -> minQuartos == null || imovel.getNumQuartos() >= minQuartos)
            .filter(imovel -> minBanheiros == null || imovel.getNumBanheiros() >= minBanheiros)
            .filter(imovel -> minArea == null || imovel.getAreaM2().compareTo(BigDecimal.valueOf(minArea)) >= 0)
            .filter(imovel -> aceitaPets == null || imovel.getAceitaPets().equals(aceitaPets))
            .collect(java.util.stream.Collectors.toList());
    }

    public Imovel criarImovel(Imovel imovel) {
        validarDadosImovel(imovel);
        
        // Sanitizar dados
        imovel.setTitulo(sanitizarTexto(imovel.getTitulo()));
        imovel.setDescricao(sanitizarTexto(imovel.getDescricao()));
        imovel.setCidade(sanitizarTexto(imovel.getCidade()));
        imovel.setEstado(imovel.getEstado().toUpperCase().trim());
        imovel.setEndereco(sanitizarTexto(imovel.getEndereco()));
        
        // Definir status padrão se não informado
        if (imovel.getStatus() == null) {
            imovel.setStatus(Imovel.StatusImovel.DISPONIVEL);
        }
        
        return imovelRepository.save(imovel);
    }

    public Imovel atualizarImovel(Long id, Imovel imovelAtualizado) {
        Imovel imovelExistente = imovelRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado"));

        validarDadosImovel(imovelAtualizado);

        // Atualizar campos
        imovelExistente.setTitulo(sanitizarTexto(imovelAtualizado.getTitulo()));
        imovelExistente.setDescricao(sanitizarTexto(imovelAtualizado.getDescricao()));
        imovelExistente.setTipoImovel(imovelAtualizado.getTipoImovel());
        imovelExistente.setCidade(sanitizarTexto(imovelAtualizado.getCidade()));
        imovelExistente.setEstado(imovelAtualizado.getEstado().toUpperCase().trim());
        imovelExistente.setEndereco(sanitizarTexto(imovelAtualizado.getEndereco()));
        imovelExistente.setNumQuartos(imovelAtualizado.getNumQuartos());
        imovelExistente.setNumBanheiros(imovelAtualizado.getNumBanheiros());
        imovelExistente.setAreaM2(imovelAtualizado.getAreaM2());
        imovelExistente.setPrecoAluguel(imovelAtualizado.getPrecoAluguel());
        imovelExistente.setPrecoVenda(imovelAtualizado.getPrecoVenda());
        imovelExistente.setStatus(imovelAtualizado.getStatus());
        imovelExistente.setAceitaPets(imovelAtualizado.getAceitaPets());
        imovelExistente.setMobiliado(imovelAtualizado.getMobiliado());

        return imovelRepository.save(imovelExistente);
    }

    public void deletarImovel(Long id) {
        if (!imovelRepository.existsById(id)) {
            throw new IllegalArgumentException("Imóvel não encontrado");
        }
        imovelRepository.deleteById(id);
    }

    public Imovel atualizarStatus(Long id, String novoStatus) {
        Imovel imovel = imovelRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Imóvel não encontrado"));
        
        try {
            Imovel.StatusImovel status = Imovel.StatusImovel.valueOf(novoStatus.toUpperCase());
            imovel.setStatus(status);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Status inválido: " + novoStatus);
        }
        
        return imovelRepository.save(imovel);
    }

    public List<Imovel> buscarPorProprietario(Long proprietarioId) {
        // Implementação simplificada
        return imovelRepository.findAll().stream()
            .filter(imovel -> imovel.getProprietario() != null && 
                             imovel.getProprietario().getId().equals(proprietarioId))
            .collect(java.util.stream.Collectors.toList());
    }

    // Métodos de validação privados
    private void validarDadosImovel(Imovel imovel) {
        if (imovel == null) {
            throw new IllegalArgumentException("Dados do imóvel não podem ser nulos");
        }

        // Validar título
        if (imovel.getTitulo() == null || imovel.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }
        if (imovel.getTitulo().trim().length() < 5) {
            throw new IllegalArgumentException("Título deve ter pelo menos 5 caracteres");
        }
        if (imovel.getTitulo().trim().length() > 200) {
            throw new IllegalArgumentException("Título deve ter no máximo 200 caracteres");
        }

        // Validar tipo de imóvel
        if (imovel.getTipoImovel() == null) {
            throw new IllegalArgumentException("Tipo de imóvel é obrigatório");
        }

        // Validar cidade
        if (imovel.getCidade() == null || imovel.getCidade().trim().isEmpty()) {
            throw new IllegalArgumentException("Cidade é obrigatória");
        }

        // Validar estado
        if (imovel.getEstado() == null || imovel.getEstado().trim().isEmpty()) {
            throw new IllegalArgumentException("Estado é obrigatório");
        }
        if (imovel.getEstado().trim().length() != 2) {
            throw new IllegalArgumentException("Estado deve ter 2 caracteres (ex: SP, RJ)");
        }

        // Validar endereço
        if (imovel.getEndereco() == null || imovel.getEndereco().trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço é obrigatório");
        }

        // Validar números (não podem ser negativos)
        if (imovel.getNumQuartos() != null && imovel.getNumQuartos() < 0) {
            throw new IllegalArgumentException("Número de quartos não pode ser negativo");
        }
        if (imovel.getNumBanheiros() != null && imovel.getNumBanheiros() < 0) {
            throw new IllegalArgumentException("Número de banheiros não pode ser negativo");
        }
        if (imovel.getAreaM2() != null && imovel.getAreaM2().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Área deve ser maior que zero");
        }

        // Validar preços
        if (imovel.getPrecoAluguel() != null && imovel.getPrecoAluguel().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço de aluguel não pode ser negativo");
        }
        if (imovel.getPrecoVenda() != null && imovel.getPrecoVenda().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço de venda não pode ser negativo");
        }

        // Validar que pelo menos um preço foi informado
        if ((imovel.getPrecoAluguel() == null || imovel.getPrecoAluguel().compareTo(BigDecimal.ZERO) == 0) &&
            (imovel.getPrecoVenda() == null || imovel.getPrecoVenda().compareTo(BigDecimal.ZERO) == 0)) {
            throw new IllegalArgumentException("Pelo menos um preço (aluguel ou venda) deve ser informado");
        }
    }

    private String sanitizarTexto(String texto) {
        if (texto == null) return null;
        
        // Remove caracteres perigosos e normaliza espaços
        return texto.trim()
                   .replaceAll("[<>\"'&]", "") // Remove caracteres HTML perigosos
                   .replaceAll("\\s+", " ");   // Normaliza espaços múltiplos
    }
}

