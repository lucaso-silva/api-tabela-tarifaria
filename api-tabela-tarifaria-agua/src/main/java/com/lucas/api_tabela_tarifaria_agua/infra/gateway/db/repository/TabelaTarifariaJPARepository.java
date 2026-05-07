package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.repository;

import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity.TabelaTarifariaJPA;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TabelaTarifariaJPARepository extends JpaRepository<TabelaTarifariaJPA, Long> {
    Optional<TabelaTarifariaJPA> findFirstByTabelaAtivaTrueOrderByDataInicioDesc();
}
