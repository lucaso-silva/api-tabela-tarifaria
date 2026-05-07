package com.lucas.api_tabela_tarifaria_agua.infra.controller;

import com.lucas.api_tabela_tarifaria_agua.core.dto.CalculoInput;
import com.lucas.api_tabela_tarifaria_agua.core.dto.CalculoOutput;
import com.lucas.api_tabela_tarifaria_agua.core.usecase.CalcularValorAPagar;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/calculos")
public class CalculoController {
    private final CalcularValorAPagar calcularValorAPagar;

    @PostMapping
    public ResponseEntity<CalculoOutput> calculo(@Valid @RequestBody CalculoInput input){
        var output =  calcularValorAPagar.calcular(input);

        return ResponseEntity.ok(output);
    }
}
