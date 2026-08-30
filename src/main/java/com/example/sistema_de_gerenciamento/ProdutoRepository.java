package com.example.sistema_de_gerenciamento;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    @Query("SELECT p FROM Produto p WHERE p.nome = :nome")
    Page<Produto> buscarPorNome(
            @Param("nome") String nome,
            Pageable pageable
    );

    Page<Produto> findByNomeContainingIgnoreCase(
            String nome,
            Pageable pageable
    );
}