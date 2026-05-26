package com.lucas.api_tabela_tarifaria_agua.infra.controller;

import com.lucas.api_tabela_tarifaria_agua.core.dto.CriarTabelaInput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CriarTabelaOutput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.TabelaTarifariaOutput;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.CriarTabelaTarifaria;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.ExcluirTabelaTarifaria;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.ListarTabelasTarifarias;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@Validated
@AllArgsConstructor
@RequestMapping("/api/tabelas-tarifarias")
public class TabelaTarifariaController {
    private final CriarTabelaTarifaria criarTabelaTarifaria;
    private final ListarTabelasTarifarias listarTabelas;
    private final ExcluirTabelaTarifaria excluirTabela;

    @PostMapping
    public ResponseEntity<CriarTabelaOutput> create(@Valid @RequestBody CriarTabelaInput criarTabelaInput){
        var output = criarTabelaTarifaria.create(criarTabelaInput);
        var uri = URI.create("/api/tabelas-tarifarias/" + output.id());

        return ResponseEntity.created(uri).body(output);
    }

    @GetMapping
    public ResponseEntity<List<TabelaTarifariaOutput>> listAll(@RequestParam @Min(1) int pagina,
                                                               @RequestParam @Min(1) int itens) {
        var output = listarTabelas.listAll(pagina, itens);

        return ResponseEntity.ok(output);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        excluirTabela.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}

