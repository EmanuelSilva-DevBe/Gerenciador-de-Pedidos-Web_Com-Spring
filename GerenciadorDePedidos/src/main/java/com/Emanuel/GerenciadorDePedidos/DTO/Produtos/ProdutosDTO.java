package com.Emanuel.GerenciadorDePedidos.DTO.Produtos;

import com.Emanuel.GerenciadorDePedidos.Domains.Catalogo.CategoriaDeProdutos;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutosDTO(
        Long id,

        String sku,

        @NotBlank
        String nomeProduto,

        @NotNull @Positive
        BigDecimal precoProduto,

        String descricaoProduto,

        Boolean ativo,

        CategoriaDeProdutos categoria) {
}
