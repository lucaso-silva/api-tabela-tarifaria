package com.lucas.api_tabela_tarifaria_agua.core.domain;

import com.lucas.api_tabela_tarifaria_agua.core.exception.DomainException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class CategoriaConsumidor {
    private Long id;
    private TipoConsumidor tipoConsumidor;
    private List<FaixaConsumo> faixasConsumo;

    private CategoriaConsumidor(TipoConsumidor tipoConsumidor){
        setTipoConsumidor(tipoConsumidor);
        this.faixasConsumo = new ArrayList<>();
    }

    private CategoriaConsumidor(Long id, TipoConsumidor tipoConsumidor, List<FaixaConsumo> faixasConsumo) {
        this(tipoConsumidor);
        this.id = id;
        this.faixasConsumo = new ArrayList<>(faixasConsumo);
    }

    public static CategoriaConsumidor novaCategoria(TipoConsumidor tipoConsumidor, List<FaixaConsumo> novasFaixasConsumo){
        var novaCategoria = new CategoriaConsumidor(tipoConsumidor);
        novasFaixasConsumo.forEach(novaCategoria::addFaixaConsumo);

        return novaCategoria;
    }

    public static CategoriaConsumidor restore(Long id, TipoConsumidor tipoConsumidor, List<FaixaConsumo> faixasConsumo) {
        return new CategoriaConsumidor(id, tipoConsumidor, faixasConsumo);
    }

    private void setTipoConsumidor(TipoConsumidor tipoConsumidor) {
        if(tipoConsumidor == null){
            throw new DomainException("Tipo Consumidor deve ser informado.");
        }
        this.tipoConsumidor = tipoConsumidor;
    }

    public void addFaixaConsumo(FaixaConsumo novaFaixaConsumo) {
        if(novaFaixaConsumo == null) {
            throw new DomainException("Faixa de consumo nao pode ser null");
        }

        faixasConsumo.forEach(faixa -> {
            var novaFaixaConsumoFim = novaFaixaConsumo.getFaixaFim() != null ? novaFaixaConsumo.getFaixaFim() : Integer.MAX_VALUE;
            var faixaConsumoFim = faixa.getFaixaFim() != null ? faixa.getFaixaFim() : Integer.MAX_VALUE;

            if(novaFaixaConsumo.getFaixaInicio() <= faixaConsumoFim && faixa.getFaixaInicio() <= novaFaixaConsumoFim) {
                throw new DomainException("Faixa de consumo nao pode se sobrepor");
            }
        });

        this.faixasConsumo.add(novaFaixaConsumo);
    }

    public void removeFaixaConsumo(FaixaConsumo faixaConsumo) {
        if(faixaConsumo == null) {
            throw new DomainException("Faixa de consumo nao pode ser null");
        }
        if(!this.faixasConsumo.contains(faixaConsumo)) {
            throw new DomainException("Faixa de consumo nao encontrada");
        }

        this.faixasConsumo.remove(faixaConsumo);
    }
}
