package com.cmsbusiness.imoclik.repository;

import com.cmsbusiness.imoclik.model.Imovel;
import com.cmsbusiness.imoclik.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ImovelRepository extends JpaRepository<Imovel, Long> {

    List<Imovel> findByProprietario(Usuario proprietario);

    List<Imovel> findByStatus(Imovel.StatusImovel status);

    List<Imovel> findByTipoImovel(Imovel.TipoImovel tipoImovel);

    List<Imovel> findByCidadeIgnoreCase(String cidade);

    List<Imovel> findByEstadoIgnoreCase(String estado);

    @Query("SELECT i FROM Imovel i WHERE i.precoAluguel BETWEEN :precoMin AND :precoMax")
    List<Imovel> findByPrecoAluguelBetween(@Param("precoMin") BigDecimal precoMin, @Param("precoMax") BigDecimal precoMax);

    @Query("SELECT i FROM Imovel i WHERE i.precoVenda BETWEEN :precoMin AND :precoMax")
    List<Imovel> findByPrecoVendaBetween(@Param("precoMin") BigDecimal precoMin, @Param("precoMax") BigDecimal precoMax);

    @Query("SELECT i FROM Imovel i WHERE i.numQuartos >= :numQuartos")
    List<Imovel> findByNumQuartosGreaterThanEqual(@Param("numQuartos") Integer numQuartos);

    @Query("SELECT i FROM Imovel i WHERE i.aceitaPets = :aceitaPets")
    List<Imovel> findByAceitaPets(@Param("aceitaPets") Boolean aceitaPets);

    @Query("SELECT i FROM Imovel i WHERE i.mobiliado = :mobiliado")
    List<Imovel> findByMobiliado(@Param("mobiliado") Boolean mobiliado);

    @Query("SELECT i FROM Imovel i WHERE LOWER(i.titulo) LIKE LOWER(CONCAT('%', :termo, '%')) OR LOWER(i.descricao) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Imovel> findByTituloOrDescricaoContaining(@Param("termo") String termo);
}

