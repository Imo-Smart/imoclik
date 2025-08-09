package com.cmsbusiness.imoclik.service;

import com.cmsbusiness.imoclik.model.Usuario;
import com.cmsbusiness.imoclik.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Padrões de validação
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$");
    
    private static final Pattern TELEFONE_PATTERN = 
        Pattern.compile("^\\([0-9]{2}\\)\\s[0-9]{4,5}-[0-9]{4}$");

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public Usuario criarUsuario(Usuario usuario) {
        // Validações de entrada
        validarDadosUsuario(usuario);
        
        // Verificar se email já existe
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado no sistema");
        }
        
        // Criptografar senha
        if (usuario.getSenha() != null && !usuario.getSenha().isEmpty()) {
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        }
        
        // Sanitizar dados
        usuario.setNome(sanitizarTexto(usuario.getNome()));
        usuario.setEmail(usuario.getEmail().toLowerCase().trim());
        
        return usuarioRepository.save(usuario);
    }

    public Usuario atualizarUsuario(Long id, Usuario usuarioAtualizado) {
        Usuario usuarioExistente = usuarioRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        // Validar dados atualizados
        validarDadosUsuario(usuarioAtualizado);
        
        // Verificar se novo email já existe (se foi alterado)
        if (!usuarioExistente.getEmail().equals(usuarioAtualizado.getEmail())) {
            if (usuarioRepository.findByEmail(usuarioAtualizado.getEmail()).isPresent()) {
                throw new IllegalArgumentException("Email já cadastrado no sistema");
            }
        }

        // Atualizar campos
        usuarioExistente.setNome(sanitizarTexto(usuarioAtualizado.getNome()));
        usuarioExistente.setEmail(usuarioAtualizado.getEmail().toLowerCase().trim());
        usuarioExistente.setTipoUsuario(usuarioAtualizado.getTipoUsuario());
        usuarioExistente.setTelefone(usuarioAtualizado.getTelefone());
        usuarioExistente.setDocumento(usuarioAtualizado.getDocumento());

        // Atualizar senha apenas se fornecida
        if (usuarioAtualizado.getSenha() != null && !usuarioAtualizado.getSenha().isEmpty()) {
            usuarioExistente.setSenha(passwordEncoder.encode(usuarioAtualizado.getSenha()));
        }

        return usuarioRepository.save(usuarioExistente);
    }

    public void deletarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    public boolean verificarSenha(String senhaRaw, String senhaEncriptada) {
        return passwordEncoder.matches(senhaRaw, senhaEncriptada);
    }

    public List<Usuario> buscarPorTipo(String tipoUsuario) {
        try {
            Usuario.TipoUsuario tipo = Usuario.TipoUsuario.valueOf(tipoUsuario.toUpperCase());
            return usuarioRepository.findByTipoUsuario(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de usuário inválido: " + tipoUsuario);
        }
    }

    // Métodos de validação privados
    private void validarDadosUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Dados do usuário não podem ser nulos");
        }

        // Validar nome
        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (usuario.getNome().trim().length() < 2) {
            throw new IllegalArgumentException("Nome deve ter pelo menos 2 caracteres");
        }
        if (usuario.getNome().trim().length() > 100) {
            throw new IllegalArgumentException("Nome deve ter no máximo 100 caracteres");
        }

        // Validar email
        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email é obrigatório");
        }
        if (!EMAIL_PATTERN.matcher(usuario.getEmail().trim()).matches()) {
            throw new IllegalArgumentException("Formato de email inválido");
        }

        // Validar tipo de usuário
        if (usuario.getTipoUsuario() == null) {
            throw new IllegalArgumentException("Tipo de usuário é obrigatório");
        }

        // Validar telefone (se fornecido)
        if (usuario.getTelefone() != null && !usuario.getTelefone().trim().isEmpty()) {
            if (!TELEFONE_PATTERN.matcher(usuario.getTelefone().trim()).matches()) {
                throw new IllegalArgumentException("Formato de telefone inválido. Use: (XX) XXXXX-XXXX");
            }
        }

        // Validar documento (se fornecido)
        if (usuario.getDocumento() != null && !usuario.getDocumento().trim().isEmpty()) {
            String documento = usuario.getDocumento().replaceAll("[^0-9]", "");
            if (documento.length() != 11 && documento.length() != 14) {
                throw new IllegalArgumentException("Documento deve ter 11 (CPF) ou 14 (CNPJ) dígitos");
            }
        }

        // Validar senha (apenas na criação)
        if (usuario.getId() == null && (usuario.getSenha() == null || usuario.getSenha().isEmpty())) {
            throw new IllegalArgumentException("Senha é obrigatória");
        }
        if (usuario.getSenha() != null && !usuario.getSenha().isEmpty()) {
            if (usuario.getSenha().length() < 6) {
                throw new IllegalArgumentException("Senha deve ter pelo menos 6 caracteres");
            }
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

