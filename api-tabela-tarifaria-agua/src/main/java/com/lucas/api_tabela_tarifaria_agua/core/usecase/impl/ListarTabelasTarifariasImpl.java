package com.lucas.api_tabela_tarifaria_agua.core.usecase.impl;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;
import com.lucas.api_tabela_tarifaria_agua.core.dto.TabelaTarifariaOutput;
import com.lucas.api_tabela_tarifaria_agua.core.gateway.TabelaTarifariaGateway;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.ListarTabelasTarifarias;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
@Transactional(readOnly = true)
public class ListarTabelasTarifariasImpl implements ListarTabelasTarifarias {
    private final TabelaTarifariaGateway tabelaTarifariaGateway;

    @Override
    public List<TabelaTarifariaOutput> listAll(int page, int itens) {

        List<TabelaTarifaria> listaTabelas = tabelaTarifariaGateway.listAll(PageRequest.of(page-1, itens));

        return listaTabelas.stream()
                .map(TabelaTarifariaOutput::from)
                .toList();
    }
}
