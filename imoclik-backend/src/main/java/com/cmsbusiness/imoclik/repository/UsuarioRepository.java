package com.cmsbusiness.imoclik.repository;

import com.cmsbusiness.imoclik.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    Optional<Usuario> findByDocumento(String documento);

    boolean existsByEmail(String email);

    boolean existsByDocumento(String documento);

    @Query("SELECT u FROM Usuario u WHERE u.tipoUsuario = :tipoUsuario")
    List<Usuario> findByTipoUsuario(@Param("tipoUsuario") Usuario.TipoUsuario tipoUsuario);

    @Query("SELECT u FROM Usuario u WHERE u.nome LIKE %:nome%")
    List<Usuario> findByNomeContaining(@Param("nome") String nome);
}

