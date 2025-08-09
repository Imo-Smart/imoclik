package com.cmsbusiness.imoclik.repository;

import com.cmsbusiness.imoclik.model.Contrato;
import com.cmsbusiness.imoclik.model.Imovel;
import com.cmsbusiness.imoclik.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    List<Contrato> findByLocador(Usuario locador);

    List<Contrato> findByLocatario(Usuario locatario);

    List<Contrato> findByImovel(Imovel imovel);

    List<Contrato> findByStatusContrato(Contrato.StatusContrato statusContrato);

    List<Contrato> findByTipoContrato(Contrato.TipoContrato tipoContrato);

    @Query("SELECT c FROM Contrato c WHERE c.locador = :usuario OR c.locatario = :usuario")
    List<Contrato> findByUsuario(@Param("usuario") Usuario usuario);

    @Query("SELECT c FROM Contrato c WHERE c.statusContrato = :status AND c.locador = :locador")
    List<Contrato> findByStatusContratoAndLocador(@Param("status") Contrato.StatusContrato status, @Param("locador") Usuario locador);

    @Query("SELECT c FROM Contrato c WHERE c.statusContrato = :status AND c.locatario = :locatario")
    List<Contrato> findByStatusContratoAndLocatario(@Param("status") Contrato.StatusContrato status, @Param("locatario") Usuario locatario);
}

