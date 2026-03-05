package com.monteiro.base.domain.repository;

import com.monteiro.base.domain.entity.TesteEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface TesteEntityRepository extends JpaRepository<TesteEntity, UUID> {

    @Query("""
        SELECT 
            t 
        FROM TesteEntity t 
        WHERE 
            (:nome is null or lower(t.nome) like lower(concat('%', :nome, '%')))     
        """)
    Page<TesteEntity> findAllPage(Pageable pageable, @Param("nome") String nome);

}
