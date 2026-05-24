package com.lucas.api_tabela_tarifaria_agua.core.dto;

import com.lucas.api_tabela_tarifaria_agua.core.domain.CategoriaConsumidor;
import com.lucas.api_tabela_tarifaria_agua.core.domain.FaixaConsumo;
import com.lucas.api_tabela_tarifaria_agua.core.domain.TipoConsumidor;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Comparator;
import java.util.List;

public record CategoriaDto(@NotNull(message = "O tipo de consumidor deve ser informado")
                            TipoConsumidor tipoConsumidor,
                           @Valid
                            @NotEmpty(message = "A lista de faixas de consumo deve conter pelo menos uma faixa")
                            List<FaixaConsumoDto> faixasConsumo) {
    public static CategoriaDto from(CategoriaConsumidor categoriaConsumidor) {
        return new CategoriaDto(categoriaConsumidor.getTipoConsumidor(),
                categoriaConsumidor.getFaixasConsumo().stream()
                        .sorted(Comparator.comparing(FaixaConsumo::getFaixaInicio))
                        .map(FaixaConsumoDto::from)
                        .toList());
    }
}
