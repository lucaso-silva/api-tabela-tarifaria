package com.lucas.api_tabela_tarifaria_agua.core.gateway;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;

import java.util.List;
import java.util.Optional;

public interface TabelaTarifariaGateway {
    TabelaTarifaria save(TabelaTarifaria tabelaTarifaria);

    List<TabelaTarifaria> listAll();

    Optional<TabelaTarifaria> findById(Long id);

    Optional<TabelaTarifaria> findActive();
}
