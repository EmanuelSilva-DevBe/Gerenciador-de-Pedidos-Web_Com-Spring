package com.Emanuel.GerenciadorDePedidos.Controller;

import com.Emanuel.GerenciadorDePedidos.DTO.DadosAutenticacao;
import com.Emanuel.GerenciadorDePedidos.Domains.Usuarios.Usuarios;
import com.Emanuel.GerenciadorDePedidos.Infra.Configuration.Authentication.DadosToken;
import com.Emanuel.GerenciadorDePedidos.Infra.Configuration.Authentication.TokenService;
import jakarta.validation.Valid;
import jakarta.xml.bind.annotation.XmlAnyElement;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/login")
public class UsuarioController {

    private final AuthenticationManager manager;
    private final TokenService tokenService;

    public UsuarioController(AuthenticationManager manager,  TokenService tokenService) {
        this.manager = manager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity login(@RequestBody @Valid DadosAutenticacao dados) {

        var token = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var auth = manager.authenticate(token);
        var tokenJWT = tokenService.geraToken((Usuarios) auth.getPrincipal());

        return ResponseEntity.ok(new DadosToken(tokenJWT));
    }

}
