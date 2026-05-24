package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.repository;

import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity.TabelaTarifariaJPA;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TabelaTarifariaJPARepository extends JpaRepository<TabelaTarifariaJPA, Long> {

    @Override
    @EntityGraph(attributePaths = {
            "categorias",
            "categorias.faixasConsumo"
    })
    List<TabelaTarifariaJPA> findAll();

    @EntityGraph(attributePaths = {
            "categorias",
            "categorias.faixasConsumo"
    })
    Optional<TabelaTarifariaJPA> findFirstByTabelaAtivaTrueOrderByDataInicioDesc();
}
