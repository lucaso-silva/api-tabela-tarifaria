package com.lucas.api_tabela_tarifaria_agua.core.usecase.impl;

import com.lucas.api_tabela_tarifaria_agua.core.exception.TabelaTarifariaNotFoundException;
import com.lucas.api_tabela_tarifaria_agua.core.gateway.TabelaTarifariaGateway;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.ExcluirTabelaTarifaria;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
@Transactional
public class ExcluirTabelaTarifariaImpl implements ExcluirTabelaTarifaria {
    private final TabelaTarifariaGateway tabelaTarifariaGateway;

    @Override
    public void deleteById(Long id) {
        var tabela =  tabelaTarifariaGateway.findById(id)
                .orElseThrow(()-> new TabelaTarifariaNotFoundException("Tabela tarifária com id '%s' não encontrada".formatted(id)));

        tabela.desativar();
        tabelaTarifariaGateway.save(tabela);
    }
}
