package com.cmsbusiness.imoclik.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name = "fotos")
public class Foto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "imovel_id", nullable = false)
    private Imovel imovel;

    @NotBlank
    @Size(max = 500)
    @Column(name = "url_foto", nullable = false)
    private String urlFoto;

    @Size(max = 255)
    @Column(name = "descricao_foto")
    private String descricaoFoto;

    @Column(name = "foto_principal")
    private Boolean fotoPrincipal = false;

    // Construtores
    public Foto() {}

    public Foto(Imovel imovel, String urlFoto, String descricaoFoto) {
        this.imovel = imovel;
        this.urlFoto = urlFoto;
        this.descricaoFoto = descricaoFoto;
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

    public String getUrlFoto() {
        return urlFoto;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public String getDescricaoFoto() {
        return descricaoFoto;
    }

    public void setDescricaoFoto(String descricaoFoto) {
        this.descricaoFoto = descricaoFoto;
    }

    public Boolean getFotoPrincipal() {
        return fotoPrincipal;
    }

    public void setFotoPrincipal(Boolean fotoPrincipal) {
        this.fotoPrincipal = fotoPrincipal;
    }
}

