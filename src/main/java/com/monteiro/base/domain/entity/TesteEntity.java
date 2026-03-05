package com.monteiro.base.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "TAB_TESTE_ENTITY")
public class TesteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "IDT_TESTE", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "NOM_TESTE", nullable = false)
    private String nome;

}
