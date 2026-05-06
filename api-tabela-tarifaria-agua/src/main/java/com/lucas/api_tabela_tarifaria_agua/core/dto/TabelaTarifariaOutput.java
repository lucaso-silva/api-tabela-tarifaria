package com.lucas.api_tabela_tarifaria_agua.core.dto;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;

import java.time.LocalDateTime;
import java.util.List;

public record TabelaTarifariaOutput(Long id,
                                    String nome,
                                    LocalDateTime dataInicio,
                                    LocalDateTime dataFim,
                                    boolean tabelaAtiva,
                                    List<CategoriaDto> categorias) {
    public static TabelaTarifariaOutput from(TabelaTarifaria tabelaTarifaria) {
        return new TabelaTarifariaOutput(tabelaTarifaria.getId(),
                tabelaTarifaria.getNome(),
                tabelaTarifaria.getDataInicio(),
                tabelaTarifaria.getDataFim(),
                tabelaTarifaria.isTabelaAtiva(),
                tabelaTarifaria.getCategorias().stream()
                        .map(CategoriaDto::from)
                        .toList());
    }
}
