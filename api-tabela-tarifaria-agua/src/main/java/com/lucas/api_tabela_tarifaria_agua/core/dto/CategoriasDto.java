package com.lucas.api_tabela_tarifaria_agua.core.dto;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TipoConsumidor;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CategoriasDto(@NotNull(message = "O tipo de consumidor deve ser informado")
                            TipoConsumidor tipoConsumidor,
                            @Valid
                            @NotEmpty(message = "A lista de faixas de consumo deve conter pelo menos uma faixa")
                            List<FaixaConsumoDto> faixasConsumo) {
}
