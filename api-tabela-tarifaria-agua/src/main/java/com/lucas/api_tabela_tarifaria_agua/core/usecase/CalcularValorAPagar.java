package com.lucas.api_tabela_tarifaria_agua.core.usecase;

import com.lucas.api_tabela_tarifaria_agua.core.dto.CalculoInput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CalculoOutput;

public interface CalcularValorAPagar {
    CalculoOutput calcular(CalculoInput input);
}
