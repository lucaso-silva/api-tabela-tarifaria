package com.lucas.api_tabela_tarifaria_agua.core.usecase.impl;

import com.lucas.api_tabela_tarifaria_agua.core.domain.FaixaConsumo;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CalculoInput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CalculoOutput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.DetalhamentoPorFaixas;
import com.lucas.api_tabela_tarifaria_agua.core.dto.FaixaOutput;
import com.lucas.api_tabela_tarifaria_agua.core.exception.CategoriaConsumoNotFoundExeption;
import com.lucas.api_tabela_tarifaria_agua.core.exception.TabelaTarifariaNotFoundException;
import com.lucas.api_tabela_tarifaria_agua.core.gateway.TabelaTarifariaGateway;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.CalcularValorAPagar;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@AllArgsConstructor
@Service
@Transactional(readOnly = true)
public class CalcularValorAPagarImpl implements CalcularValorAPagar {
    private final TabelaTarifariaGateway tabelaTarifariaGateway;

    @Override
    public CalculoOutput calcular(CalculoInput input) {
        var tabelaAtiva = tabelaTarifariaGateway.findActive()
                .orElseThrow(() -> new TabelaTarifariaNotFoundException("Nenhuma Tabela Tarifaria ativa encontrada"));

        var categoria = tabelaAtiva.getCategorias().stream()
                .filter(c -> c.getTipoConsumidor().equals(input.categoria()))
                .findFirst()
                .orElseThrow(() -> new CategoriaConsumoNotFoundExeption("Categoria de consumo nao encontrada"));

        var faixas = categoria.getFaixasConsumo().stream()
                .sorted(Comparator.comparing(FaixaConsumo::getFaixaInicio))
                .toList();

        int consumoRestante = input.consumo();
        BigDecimal valorTotal = BigDecimal.ZERO;
        List<DetalhamentoPorFaixas> detalhamento = new ArrayList<>();

        for (FaixaConsumo faixaConsumo : faixas) {
            if (consumoRestante <= 0) {
                break;
            }

            var faixaInicio = faixaConsumo.getFaixaInicio();
            var faixaFim = faixaConsumo.getFaixaFim();
            int capacidadeFaixa;

            if (faixaFim == null) {
                capacidadeFaixa = consumoRestante;

            } else {
                if (faixaInicio == 0) {
                    capacidadeFaixa = faixaFim;
                } else {
                    capacidadeFaixa = faixaFim - faixaInicio + 1;
                }
            }

            int consumoNaFaixa = Math.min(consumoRestante, capacidadeFaixa);
            BigDecimal subtotal = faixaConsumo.getValor().multiply(BigDecimal.valueOf(consumoNaFaixa));

            valorTotal = valorTotal.add(subtotal);

            detalhamento.add(new DetalhamentoPorFaixas(
                    new FaixaOutput(faixaInicio,
                            faixaFim),
                    consumoNaFaixa,
                    faixaConsumo.getValor(),
                    subtotal)
            );

            consumoRestante -= consumoNaFaixa;
        }

        return new CalculoOutput(
                categoria.getTipoConsumidor().name(),
                input.consumo(),
                valorTotal,
                detalhamento
        );
    }
}
