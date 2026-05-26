package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.mapper;

import com.lucas.api_tabela_tarifaria_agua.core.domain.CategoriaConsumidor;
import com.lucas.api_tabela_tarifaria_agua.core.domain.FaixaConsumo;
import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;
import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity.CategoriaConsumidorJPA;
import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity.FaixaConsumoJPA;
import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity.TabelaTarifariaJPA;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class TabelaTarifariaMapper {
    public TabelaTarifariaJPA toEntity(TabelaTarifaria tabelaTarifaria) {
        var tabelaEntity = TabelaTarifariaJPA.builder()
                .id(tabelaTarifaria.getId())
                .nome(tabelaTarifaria.getNome())
                .dataCriacao(tabelaTarifaria.getDataCriacao())
                .dataInicio(tabelaTarifaria.getDataInicio())
                .dataFim(tabelaTarifaria.getDataFim())
                .tabelaAtiva(tabelaTarifaria.isTabelaAtiva())
                .build();

        var categorias = tabelaTarifaria.getCategorias().stream()
                .map(categoria -> toEntity(categoria,tabelaEntity))
                .collect(Collectors.toSet());

        tabelaEntity.setCategorias(categorias);

        return tabelaEntity;
    }

    private CategoriaConsumidorJPA toEntity(CategoriaConsumidor categoriaConsumidor, TabelaTarifariaJPA tabelaTarifariaJPA) {
        var categoriaEntity = CategoriaConsumidorJPA.builder()
                .id(categoriaConsumidor.getId())
                .tipoConsumidor(categoriaConsumidor.getTipoConsumidor())
                .tabelaTarifaria(tabelaTarifariaJPA)
                .build();

        var faixas = categoriaConsumidor.getFaixasConsumo().stream()
                .map(faixa -> toEntity(faixa, categoriaEntity))
                .collect(Collectors.toSet());

        categoriaEntity.setFaixasConsumo(faixas);

        return categoriaEntity;
    }

    private FaixaConsumoJPA toEntity(FaixaConsumo faixaConsumo,CategoriaConsumidorJPA categoriaJpa){
        return FaixaConsumoJPA.builder()
                .id(faixaConsumo.getId())
                .faixaInicio(faixaConsumo.getFaixaInicio())
                .faixaFim(faixaConsumo.getFaixaFim())
                .valor(faixaConsumo.getValor())
                .categoriaConsumidor(categoriaJpa)
                .build();
    }

    public TabelaTarifaria toDomain(TabelaTarifariaJPA tabelaTarifariaJPA) {
        return TabelaTarifaria.restore(
                tabelaTarifariaJPA.getId(),
                tabelaTarifariaJPA.getNome(),
                tabelaTarifariaJPA.getDataCriacao(),
                tabelaTarifariaJPA.getDataInicio(),
                tabelaTarifariaJPA.getDataFim(),
                tabelaTarifariaJPA.isTabelaAtiva(),
                tabelaTarifariaJPA.getCategorias().stream()
                        .map(this::toDomain)
                        .toList());
    }

    private CategoriaConsumidor toDomain(CategoriaConsumidorJPA categoriaJPA){
        return CategoriaConsumidor.restore(
                categoriaJPA.getId(),
                categoriaJPA.getTipoConsumidor(),
                categoriaJPA.getFaixasConsumo().stream()
                        .map(this::toDomain)
                        .toList()
        );
    }

    private FaixaConsumo toDomain(FaixaConsumoJPA faixaConsumoJPA){
        return new FaixaConsumo(faixaConsumoJPA.getId(),
                faixaConsumoJPA.getFaixaInicio(),
                faixaConsumoJPA.getFaixaFim(),
                faixaConsumoJPA.getValor());
    }
}
