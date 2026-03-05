package com.monteiro.base.domain.service;

import com.monteiro.base.api.dto.FiltroTesteDTO;
import com.monteiro.base.api.dto.TesteDto;
import com.monteiro.base.core.modelmapper.MapperConvert;
import com.monteiro.base.domain.entity.TesteEntity;
import com.monteiro.base.domain.repository.TesteEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TesteEntityService {

    private final TesteEntityRepository testeEntityRepository;
    private final MapperConvert mapper;

    public Page<TesteDto> getListPage(FiltroTesteDTO filtro) {
        int page = filtro.getPage();
        int size = filtro.getSize();
        String nome = Objects.nonNull(filtro.getNome()) ? filtro.getNome() : null;

        var listTest = testeEntityRepository.findAllPage(PageRequest.of(page, size), nome);

        return mapper.colectionPageDto(listTest, TesteDto.class);
    }

    public void save(TesteDto dto) {
        testeEntityRepository.save(mapper.dtoToentidade(dto, TesteEntity.class));
    }

    public void update(UUID id, TesteDto dto) {
        var testeEntity = obterPorId(id);
        mapper.copy(dto, testeEntity);
        testeEntityRepository.save(testeEntity);
    }

    public void delete(UUID id) {
        var testeEntity = obterPorId(id);
        testeEntityRepository.delete(testeEntity);
    }

    public TesteDto findById(UUID id) {
        return mapper.entidadeToDto(obterPorId(id) , TesteDto.class) ;
    }

    private TesteEntity obterPorId(UUID id) {
        return testeEntityRepository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrato"));
    }

}
