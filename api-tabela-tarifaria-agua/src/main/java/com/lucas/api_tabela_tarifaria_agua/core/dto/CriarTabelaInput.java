package com.lucas.api_tabela_tarifaria_agua.core.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

public record CriarTabelaInput(@NotBlank(message = "Nome da Tabela deve ser informado")
                               @Size(min=5, max=50, message = "Nome da Tabela deve conter entre 5 e 50 caracteres")
                               String nome,
                               @NotNull(message = "Data de início da Tabela deve ser informada")
                               LocalDateTime dataInicio,
                               @NotNull(message = "Data de fim da Tabela deve ser informada")
                               LocalDateTime dataFim,
                               @Valid
                               @NotEmpty
                               List<CategoriasDto> categorias){
}
