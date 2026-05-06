package com.lucas.api_tabela_tarifaria_agua.core.dto;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;

import java.time.LocalDateTime;

public record CriarTabelaOutput(Long id,
                                String nome,
                                LocalDateTime dataInicio,
                                LocalDateTime dataFim,
                                boolean tabelaAtiva) {
    public static CriarTabelaOutput from(TabelaTarifaria tabelaTarifaria) {
        return new CriarTabelaOutput(tabelaTarifaria.getId(),
                tabelaTarifaria.getNome(),
                tabelaTarifaria.getDataInicio(),
                tabelaTarifaria.getDataFim(),
                tabelaTarifaria.isTabelaAtiva());
    }
}
