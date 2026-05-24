package com.lucas.api_tabela_tarifaria_agua.core.usecase;

import com.lucas.api_tabela_tarifaria_agua.core.dto.TabelaTarifariaOutput;

import java.util.List;

public interface ListarTabelasTarifarias {
    List<TabelaTarifariaOutput> listAll(int page, int size);
}
