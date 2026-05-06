package com.lucas.api_tabela_tarifaria_agua.core.usecase.impl;

import com.lucas.api_tabela_tarifaria_agua.core.domain.CategoriaConsumidor;
import com.lucas.api_tabela_tarifaria_agua.core.domain.FaixaConsumo;
import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;
import com.lucas.api_tabela_tarifaria_agua.core.domain.TipoConsumidor;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CategoriaDto;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CriarTabelaInput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CriarTabelaOutput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.FaixaConsumoDto;
import com.lucas.api_tabela_tarifaria_agua.core.exception.InvalidDataException;
import com.lucas.api_tabela_tarifaria_agua.core.gateway.TabelaTarifariaGateway;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.CriarTabelaTarifaria;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
public class CriarTabelaTarifariaImpl implements CriarTabelaTarifaria {
    private final TabelaTarifariaGateway tabelaTarifariaGateway;


    @Override
    public CriarTabelaOutput create(CriarTabelaInput input) {

        if(!input.dataFim().isAfter(input.dataInicio())){
            throw new InvalidDataException("Data final deve ser maior que data de início");
        }

        validateCategoriasDto(input.categorias());

        var categorias = input.categorias().stream()
                .map(categoria -> {
                    var faixasOrdenadas = validateFaixasConsumoDto(categoria.faixasConsumo());

                    var faixas = faixasOrdenadas.stream()
                            .map(faixa -> new FaixaConsumo(
                                    faixa.faixaInicio(),
                                    faixa.faixaFim(),
                                    faixa.valor()
                            ))
                            .toList();

                    return CategoriaConsumidor.novaCategoria(
                            categoria.tipoConsumidor(),
                            faixas
                    );
                })
                .toList();

        var status = getStatus(input.dataInicio());

        var novaTabelaTarifaria = TabelaTarifaria.novaTabela(input.nome(),
                input.dataInicio(),
                input.dataFim(),
                status,
                categorias);
        var saved = tabelaTarifariaGateway.save(novaTabelaTarifaria);

        return CriarTabelaOutput.from(saved);
    }

    private void validateCategoriasDto(List<CategoriaDto> categoriasDto){
        if (categoriasDto.size() != TipoConsumidor.values().length) {
            throw new InvalidDataException("A lista de categorias deve conter todos os tipos de consumidor");
        }

        var tiposPresentes = categoriasDto.stream()
                .map(CategoriaDto::tipoConsumidor)
                .collect(Collectors.toSet());

        var todosTipos = Set.of(TipoConsumidor.values());

        if (!tiposPresentes.equals(todosTipos)) {
            throw new InvalidDataException("A lista de categorias deve conter todos os tipos de consumidor");
        }
    }

    private List<FaixaConsumoDto> validateFaixasConsumoDto(List<FaixaConsumoDto> faixasConsumoDto){
        var sorted = faixasConsumoDto.stream()
                .sorted(Comparator.comparing(FaixaConsumoDto::faixaInicio))
                .toList();

        if (sorted.getFirst().faixaInicio() != 0) {
            throw new InvalidDataException("A primeira faixa de consumo deve iniciar em 0");
        }

        if(sorted.size() == 1 && sorted.getFirst().faixaFim() != null){
                throw new InvalidDataException("Quando houver apenas uma faixa, faixaFim deve ser nulo");
        }

        for (int i = 0; i < sorted.size() - 1; i++) {
            var anterior = sorted.get(i);
            var atual = sorted.get(i + 1);

            if (anterior.faixaFim() == null) {
                throw new InvalidDataException("Apenas a última faixa pode ter faixaFim nulo");
            }

            if (atual.faixaInicio() != anterior.faixaFim() + 1) {
                throw new InvalidDataException("As faixas devem ser consecutivas sem sobreposição");
            }

            if (anterior.faixaInicio() >= anterior.faixaFim()) {
                throw new InvalidDataException("faixaInicio deve ser menor que faixaFim");
            }
        }

        var ultimo = sorted.getLast();

        if (ultimo.faixaFim() != null) {
            throw new InvalidDataException("A ultima faixa deve possuir faixaFim null");
        }

        return sorted;
    }

    private boolean getStatus(LocalDateTime dataInicio) {
        return dataInicio.isBefore(LocalDateTime.now()) || dataInicio.isEqual(LocalDateTime.now());
    }
}
