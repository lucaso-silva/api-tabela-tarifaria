package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.repository;

import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity.TabelaTarifariaJPA;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TabelaTarifariaJPARepository extends JpaRepository<TabelaTarifariaJPA, Long> {
}
