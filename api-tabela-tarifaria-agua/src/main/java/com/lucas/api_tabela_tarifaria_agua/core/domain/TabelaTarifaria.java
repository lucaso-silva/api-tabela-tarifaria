package com.lucas.api_tabela_tarifaria_agua.core.domain;

import com.lucas.api_tabela_tarifaria_agua.core.exception.DomainException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class TabelaTarifaria {
    Long id;
    String nome;
    LocalDateTime dataCriacao;
    LocalDateTime dataInicio;
    LocalDateTime dataFim;
    boolean tabelaAtiva;
    List<CategoriaConsumidor> categorias;

    private TabelaTarifaria(String nome, LocalDateTime dataInicio, LocalDateTime dataFim, boolean tabelaAtiva) {
        id = null;
        setNome(nome);
        this.dataCriacao = null;
        setDataInicio(dataInicio);
        setDataFim(dataFim);
        setTabelaAtiva(tabelaAtiva);
        this.categorias = new ArrayList<>();
    }

    public static TabelaTarifaria novaTabela(String nome, LocalDateTime dataInicio, LocalDateTime dataFim, boolean tabelaAtiva, List<CategoriaConsumidor> categorias){
        var novaTabela = new TabelaTarifaria(nome, dataInicio, dataFim, tabelaAtiva);
        categorias.forEach(novaTabela::addCategoriaConsumidor);

        return novaTabela;
    }

    private void setNome(String nome) {
        if(nome == null || nome.isBlank()){
            throw new DomainException("Nome da tabela tarifaria deve ser informado");
        }
        this.nome = nome;
    }

    private void setDataInicio(LocalDateTime dataInicio) {
        if(dataInicio == null){
            throw new DomainException("Data de inicio da Tabela Tarifaria deve ser informada.");
        }
        this.dataInicio = dataInicio;
    }

    private void setDataFim(LocalDateTime dataFim) {
        if(dataFim == null || dataFim.isBefore(dataInicio)) {
            throw new DomainException("Data final da Tarefa Tarifaria deve ser maior que data inicial");
        }
        this.dataFim = dataFim;
    }

    private void setTabelaAtiva(boolean tabelaAtiva) {
        this.tabelaAtiva = tabelaAtiva;
    }

    public void addCategoriaConsumidor(CategoriaConsumidor categoriaConsumidor) {
        if(categoriaConsumidor == null){
            throw new DomainException("Categoria consumidor não pode ser nula.");
        }
        categorias.forEach(c -> {
                    if(c.tipoConsumidor.equals(categoriaConsumidor.tipoConsumidor)){
                        throw new DomainException("Categoria consumidor ja adicionada");
                    }
                });

        this.categorias.add(categoriaConsumidor);
    }

    public void removeCategoriaConsumidor(CategoriaConsumidor categoriaConsumidor) {
        if(categoriaConsumidor == null){
            throw new DomainException("Categoria consumidor não pode ser nula.");
        }
        if(!this.categorias.contains(categoriaConsumidor)){
            throw new DomainException("Categoria consumidor ja não existe na tabela tarifária.");
        }

        this.categorias.remove(categoriaConsumidor);
    }

    public void desativar() {
        if(!this.tabelaAtiva){
            throw new DomainException("Tabela Tarifária já está inativa.");
        }
        this.tabelaAtiva = false;
    }
}
