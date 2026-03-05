package com.monteiro.base.api.controller;

import com.monteiro.base.api.dto.FiltroTesteDTO;
import com.monteiro.base.api.dto.TesteDto;
import com.monteiro.base.domain.service.TesteEntityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/teste")
@Tag(name = "Teste", description = "Operações crud de teste.")
public class TesteEntityController {

    private final TesteEntityService testeEntityService;

    @PostMapping("/filter")
    @Operation(summary = "Lista paginada", description = "Obtém uma lista paginada de Testes com filtros")
    public ResponseEntity<Page<TesteDto>> getTestesPage(FiltroTesteDTO filtro) {
        return ResponseEntity.ok(testeEntityService.getListPage(filtro));
    }

    @PostMapping
    @Operation(summary = "Salvar teste", description = "Cria um novo registro de Teste")
    public ResponseEntity<Void> saveTeste(TesteDto dto) {
        testeEntityService.save(dto);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar teste", description = "Atualiza os dados de um Teste existente via UUID")
    public ResponseEntity<Void> updateTeste(@PathVariable UUID id, TesteDto dto) {
        testeEntityService.update(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar teste", description = "Remove um Teste do sistema")
    public ResponseEntity<Void> deleteTeste(@PathVariable UUID id) {
        testeEntityService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", description = "Obtém os detalhes de um Teste específico")
    public ResponseEntity<TesteDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(testeEntityService.findById(id));
    }
}
