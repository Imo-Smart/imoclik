package com.cmsbusiness.imoclik.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "anuncios")
public class Anuncio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "imovel_id", nullable = false)
    private Imovel imovel;

    @NotBlank
    @Size(max = 200)
    @Column(name = "titulo_anuncio", nullable = false)
    private String tituloAnuncio;

    @Column(name = "descricao_anuncio", columnDefinition = "TEXT")
    private String descricaoAnuncio;

    @Column(name = "data_publicacao", nullable = false)
    private LocalDateTime dataPublicacao;

    @Column(name = "data_expiracao")
    private LocalDateTime dataExpiracao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_anuncio", nullable = false)
    private StatusAnuncio statusAnuncio = StatusAnuncio.ATIVO;

    public enum StatusAnuncio {
        ATIVO, INATIVO, PAUSADO, EXPIRADO
    }

    // Construtores
    public Anuncio() {
        this.dataPublicacao = LocalDateTime.now();
    }

    public Anuncio(Imovel imovel, String tituloAnuncio, String descricaoAnuncio) {
        this();
        this.imovel = imovel;
        this.tituloAnuncio = tituloAnuncio;
        this.descricaoAnuncio = descricaoAnuncio;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public void setImovel(Imovel imovel) {
        this.imovel = imovel;
    }

    public String getTituloAnuncio() {
        return tituloAnuncio;
    }

    public void setTituloAnuncio(String tituloAnuncio) {
        this.tituloAnuncio = tituloAnuncio;
    }

    public String getDescricaoAnuncio() {
        return descricaoAnuncio;
    }

    public void setDescricaoAnuncio(String descricaoAnuncio) {
        this.descricaoAnuncio = descricaoAnuncio;
    }

    public LocalDateTime getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(LocalDateTime dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public LocalDateTime getDataExpiracao() {
        return dataExpiracao;
    }

    public void setDataExpiracao(LocalDateTime dataExpiracao) {
        this.dataExpiracao = dataExpiracao;
    }

    public StatusAnuncio getStatusAnuncio() {
        return statusAnuncio;
    }

    public void setStatusAnuncio(StatusAnuncio statusAnuncio) {
        this.statusAnuncio = statusAnuncio;
    }
}

