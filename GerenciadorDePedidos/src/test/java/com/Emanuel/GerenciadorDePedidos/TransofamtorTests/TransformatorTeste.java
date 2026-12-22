package com.Emanuel.GerenciadorDePedidos.TransofamtorTests;

import com.Emanuel.GerenciadorDePedidos.DTO.Produtos.CadastroProdutoDTO;
import com.Emanuel.GerenciadorDePedidos.Domains.Catalogo.Produtos;
import com.Emanuel.GerenciadorDePedidos.Service.Reflections.Transformator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TransformatorTeste {
    Transformator transformator = new Transformator();
    Produtos produtos = ProdutosFIxture.produtosFIxture();


    @Test
    public void deve_transformar_classes_em_dtos() throws Exception{
        CadastroProdutoDTO cadastroProdutoDTO = transformator.transform(produtos, CadastroProdutoDTO.class);

        Assertions.assertInstanceOf(CadastroProdutoDTO.class,cadastroProdutoDTO);
        Assertions.assertTrue(cadastroProdutoDTO.ativo(), String.valueOf(produtos.getAtivo()));
        Assertions.assertEquals(produtos.getNomeProduto(), cadastroProdutoDTO.nomeProduto());
    }

}
