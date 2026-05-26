package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Table(name = "faixas_consumo")
@EqualsAndHashCode(of = "id")
public class FaixaConsumoJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "faixa_inicio", nullable = false)
    private Integer faixaInicio;

    @Column(name = "faixa_fim")
    private Integer faixaFim;

    @Column(nullable = false)
    private BigDecimal valor;

    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private CategoriaConsumidorJPA categoriaConsumidor;
}
