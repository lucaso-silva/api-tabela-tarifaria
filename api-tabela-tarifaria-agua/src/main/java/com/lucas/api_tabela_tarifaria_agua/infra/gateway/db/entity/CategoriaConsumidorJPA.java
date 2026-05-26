package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.entity;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TipoConsumidor;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Table(name = "categorias")
@EqualsAndHashCode(of = "id")
public class CategoriaConsumidorJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoConsumidor tipoConsumidor;

    @Setter
    @OneToMany(
            mappedBy = "categoriaConsumidor",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private Set<FaixaConsumoJPA> faixasConsumo;

    @ManyToOne
    @JoinColumn(name = "id_tabela_tarifaria", nullable = false)
    private TabelaTarifariaJPA tabelaTarifaria;
}
