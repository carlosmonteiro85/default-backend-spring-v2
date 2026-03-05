package com.monteiro.base.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.UUID;

@Data
@Schema(name = "Teste", description = "Representa os dados de uma entidade de Teste.")
public class TesteDto {
    private UUID id;
    private String nome;
}
