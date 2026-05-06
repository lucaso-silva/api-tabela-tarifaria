package com.lucas.api_tabela_tarifaria_agua.core.usecase;

import com.lucas.api_tabela_tarifaria_agua.core.dto.CriarTabelaInput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CriarTabelaOutput;

public interface CriarTabelaTarifaria {

    CriarTabelaOutput create(CriarTabelaInput input);
}
