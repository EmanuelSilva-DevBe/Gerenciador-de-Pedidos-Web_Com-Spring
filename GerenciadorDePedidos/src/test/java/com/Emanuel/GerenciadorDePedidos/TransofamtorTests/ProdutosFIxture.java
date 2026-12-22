package com.Emanuel.GerenciadorDePedidos.TransofamtorTests;

import com.Emanuel.GerenciadorDePedidos.Domains.Catalogo.CategoriaDeProdutos;
import com.Emanuel.GerenciadorDePedidos.Domains.Catalogo.Produtos;

import java.math.BigDecimal;


public class ProdutosFIxture {

    private ProdutosFIxture() {}


    public static Produtos produtosFIxture(){
        return new Produtos(1L, "Sabão em pó",  BigDecimal.TEN, "Um produto que deixa suas roupas limpas", true, CategoriaDeProdutos.MERCEARIA);
    }

}
