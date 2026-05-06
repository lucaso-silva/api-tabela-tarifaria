package com.lucas.api_tabela_tarifaria_agua.core.dto;

import com.lucas.api_tabela_tarifaria_agua.core.domain.FaixaConsumo;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record FaixaConsumoDto(@NotNull(message = "Faixa de consumo deve ser informada")
                              @Min(0)
                              Integer faixaInicio,
                              Integer faixaFim,
                              @NotNull(message = "Valor da faixa de consumo deve ser informado")
                              BigDecimal valor) {
    public static FaixaConsumoDto from(FaixaConsumo faixaConsumo) {
        return new FaixaConsumoDto(faixaConsumo.getFaixaInicio(),
                faixaConsumo.getFaixaFim(),
                faixaConsumo.getValor());
    }
}
