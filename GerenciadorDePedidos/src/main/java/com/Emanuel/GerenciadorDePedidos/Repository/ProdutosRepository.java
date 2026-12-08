package com.Emanuel.GerenciadorDePedidos.Repository;

import aj.org.objectweb.asm.commons.Remapper;
import com.Emanuel.GerenciadorDePedidos.DTO.Produtos.ProdutosDTO;
import com.Emanuel.GerenciadorDePedidos.Domains.Catalogo.Produtos;
import org.apache.catalina.mapper.Mapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

    List<ProdutosDTO> findByNomeProdutoContainingIgnoreCase(String nome);


    @Query("""
            SELECT p FROM produto p
            WHERE p.ativo = true            
            """)
    Page<Produtos> findAllByAtivoTrue(Pageable paginacao);
}
