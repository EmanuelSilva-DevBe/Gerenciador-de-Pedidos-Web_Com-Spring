package com.Emanuel.GerenciadorDePedidos.Controller;

import com.Emanuel.GerenciadorDePedidos.DTO.ListaProdutosDTO;
import com.Emanuel.GerenciadorDePedidos.DTO.Produtos.CadastroProdutoDTO;
import com.Emanuel.GerenciadorDePedidos.DTO.Produtos.DadosAtualizacaoDTO;
import com.Emanuel.GerenciadorDePedidos.DTO.Produtos.DadosDetalhamentoProdutoDTO;
import com.Emanuel.GerenciadorDePedidos.DTO.Produtos.ProdutosDTO;
import com.Emanuel.GerenciadorDePedidos.Domains.Catalogo.Produtos;
import com.Emanuel.GerenciadorDePedidos.Service.ProdutosServices;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/produtos")
@SecurityRequirement(name = "bearer-key")
public class ProdutosController {

    private final ProdutosServices service;

    public ProdutosController(ProdutosServices service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<ListaProdutosDTO>> listar(Pageable page) {

        if (page == null || page.toOptional().isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(service.listarTodos(page));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produtos> buscarPorId(
            @PathVariable Long id) {

        return service.buscaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Transactional
    @PostMapping("/cadastro")
    public ResponseEntity<DadosDetalhamentoProdutoDTO> cadastro(
            @Valid @RequestBody CadastroProdutoDTO dados,
            UriComponentsBuilder uriBuilder) {

        Produtos produto = service.cadastraProduto(dados);
        var uri = uriBuilder.path("/api/produtos/{id}").buildAndExpand(produto.getId()).toUri();

        return ResponseEntity.created(uri).body(new DadosDetalhamentoProdutoDTO(produto));
    }

    @Transactional
    @PutMapping("/atualiza")
    public ResponseEntity atualizaProduto(@Valid @RequestBody DadosAtualizacaoDTO dados){
        service.atualizaDadosProduto(dados);

        return ResponseEntity.ok("O produto foi atualizado com sucesso!");
    }

    @Transactional
    @DeleteMapping("/excluirProduto/{id}")
    public ResponseEntity excluirProduto(@PathVariable Long id){
        service.excluirProduto(id);

        return ResponseEntity.noContent().build();
    }

}
