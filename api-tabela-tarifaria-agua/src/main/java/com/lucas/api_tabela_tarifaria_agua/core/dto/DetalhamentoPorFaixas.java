package com.lucas.api_tabela_tarifaria_agua.core.dto;

import java.math.BigDecimal;

public record DetalhamentoPorFaixas(FaixaOutput faixa,
                                    Integer m3Cobrados,
                                    BigDecimal valorUnitario,
                                    BigDecimal subtotal
) {
}
