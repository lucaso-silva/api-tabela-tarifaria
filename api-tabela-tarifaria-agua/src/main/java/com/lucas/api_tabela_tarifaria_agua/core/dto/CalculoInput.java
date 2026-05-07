package com.lucas.api_tabela_tarifaria_agua.core.dto;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TipoConsumidor;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CalculoInput(@NotNull(message = "Tipo de consumidor deve ser informado")
                           TipoConsumidor categoria,
                           @NotNull(message = "Consumo deve ser informado")
                           @Min(value = 0, message = "Consumo deve ser maior ou igual a zero")
                           Integer consumo) {
}
