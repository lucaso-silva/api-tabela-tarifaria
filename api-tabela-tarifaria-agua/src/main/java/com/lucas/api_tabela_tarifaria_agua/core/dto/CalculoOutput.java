package com.lucas.api_tabela_tarifaria_agua.core.dto;

import java.math.BigDecimal;
import java.util.List;

public record CalculoOutput(String categoria,
                            Integer consumoTotal,
                            BigDecimal valorTotal,
                            List<DetalhamentoPorFaixas> detalhamento
                              ) {
}
