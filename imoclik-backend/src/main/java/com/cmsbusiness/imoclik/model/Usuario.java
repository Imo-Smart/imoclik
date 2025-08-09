package com.cmsbusiness.imoclik.model;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false)
    private String nome;

    @NotBlank
    @Email
    @Size(max = 100)
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Size(max = 255)
    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_usuario", nullable = false)
    private TipoUsuario tipoUsuario;

    @Size(max = 20)
    @Column(unique = true)
    private String documento;

    @Size(max = 20)
    private String telefone;

    @Column(columnDefinition = "TEXT")
    private String reputacao;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDateTime dataCadastro;

    @OneToMany(mappedBy = "proprietario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Imovel> imoveis;

    @OneToMany(mappedBy = "locador", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Contrato> contratosComoLocador;

    @OneToMany(mappedBy = "locatario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Contrato> contratosComoLocatario;

    public enum TipoUsuario {
        PROPRIETARIO, LOCATARIO, COMPRADOR, VENDEDOR
    }

    // Construtores
    public Usuario() {
        this.dataCadastro = LocalDateTime.now();
    }

    public Usuario(String nome, String email, String senha, TipoUsuario tipoUsuario) {
        this();
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.tipoUsuario = tipoUsuario;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getReputacao() {
        return reputacao;
    }

    public void setReputacao(String reputacao) {
        this.reputacao = reputacao;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public List<Imovel> getImoveis() {
        return imoveis;
    }

    public void setImoveis(List<Imovel> imoveis) {
        this.imoveis = imoveis;
    }

    public List<Contrato> getContratosComoLocador() {
        return contratosComoLocador;
    }

    public void setContratosComoLocador(List<Contrato> contratosComoLocador) {
        this.contratosComoLocador = contratosComoLocador;
    }

    public List<Contrato> getContratosComoLocatario() {
        return contratosComoLocatario;
    }

    public void setContratosComoLocatario(List<Contrato> contratosComoLocatario) {
        this.contratosComoLocatario = contratosComoLocatario;
    }
}

