package com.monteiro.base.api.dto;

import lombok.Data;

@Data
public class FiltroTesteDTO {
    private String nome;
    private int page;
    private int size;
}
