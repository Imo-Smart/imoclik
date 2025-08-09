package com.cmsbusiness.imoclik.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "imoveis")
public class Imovel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proprietario_id", nullable = false)
    private Usuario proprietario;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_imovel", nullable = false)
    private TipoImovel tipoImovel;

    @NotBlank
    @Size(max = 255)
    @Column(nullable = false)
    private String endereco;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false)
    private String cidade;

    @NotBlank
    @Size(max = 2)
    @Column(nullable = false)
    private String estado;

    @Size(max = 10)
    private String cep;

    @Positive
    @Column(name = "area_m2")
    private BigDecimal areaM2;

    @Column(name = "num_quartos")
    private Integer numQuartos;

    @Column(name = "num_banheiros")
    private Integer numBanheiros;

    @Column(name = "aceita_pets")
    private Boolean aceitaPets = false;

    private Boolean mobiliado = false;

    @Column(name = "preco_venda", precision = 12, scale = 2)
    private BigDecimal precoVenda;

    @Column(name = "preco_aluguel", precision = 12, scale = 2)
    private BigDecimal precoAluguel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusImovel status = StatusImovel.DISPONIVEL;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDateTime dataCadastro;

    @OneToMany(mappedBy = "imovel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Anuncio> anuncios;

    @OneToMany(mappedBy = "imovel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Foto> fotos;

    @OneToMany(mappedBy = "imovel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Contrato> contratos;

    public enum TipoImovel {
        CASA, APARTAMENTO, TERRENO, COMERCIAL
    }

    public enum StatusImovel {
        DISPONIVEL, ALUGADO, VENDIDO, INATIVO
    }

    // Construtores
    public Imovel() {
        this.dataCadastro = LocalDateTime.now();
    }

    public Imovel(Usuario proprietario, String titulo, TipoImovel tipoImovel, String endereco, String cidade, String estado) {
        this();
        this.proprietario = proprietario;
        this.titulo = titulo;
        this.tipoImovel = tipoImovel;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Usuario proprietario) {
        this.proprietario = proprietario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TipoImovel getTipoImovel() {
        return tipoImovel;
    }

    public void setTipoImovel(TipoImovel tipoImovel) {
        this.tipoImovel = tipoImovel;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public BigDecimal getAreaM2() {
        return areaM2;
    }

    public void setAreaM2(BigDecimal areaM2) {
        this.areaM2 = areaM2;
    }

    public Integer getNumQuartos() {
        return numQuartos;
    }

    public void setNumQuartos(Integer numQuartos) {
        this.numQuartos = numQuartos;
    }

    public Integer getNumBanheiros() {
        return numBanheiros;
    }

    public void setNumBanheiros(Integer numBanheiros) {
        this.numBanheiros = numBanheiros;
    }

    public Boolean getAceitaPets() {
        return aceitaPets;
    }

    public void setAceitaPets(Boolean aceitaPets) {
        this.aceitaPets = aceitaPets;
    }

    public Boolean getMobiliado() {
        return mobiliado;
    }

    public void setMobiliado(Boolean mobiliado) {
        this.mobiliado = mobiliado;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public BigDecimal getPrecoAluguel() {
        return precoAluguel;
    }

    public void setPrecoAluguel(BigDecimal precoAluguel) {
        this.precoAluguel = precoAluguel;
    }

    public StatusImovel getStatus() {
        return status;
    }

    public void setStatus(StatusImovel status) {
        this.status = status;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public List<Anuncio> getAnuncios() {
        return anuncios;
    }

    public void setAnuncios(List<Anuncio> anuncios) {
        this.anuncios = anuncios;
    }

    public List<Foto> getFotos() {
        return fotos;
    }

    public void setFotos(List<Foto> fotos) {
        this.fotos = fotos;
    }

    public List<Contrato> getContratos() {
        return contratos;
    }

    public void setContratos(List<Contrato> contratos) {
        this.contratos = contratos;
    }
}

