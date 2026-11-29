package com.Emanuel.GerenciadorDePedidos.Infra.Configuration.Authentication;

import com.Emanuel.GerenciadorDePedidos.Domains.Usuarios.Usuarios;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.stockflow.security.secret}")
    private String TOKEN;

    private static final String ISSUER = "API StockFlow";


    public String geraToken(Usuarios user){
        try {
            Algorithm algorithm = Algorithm.HMAC256(TOKEN);
            return JWT.create()
                    .withIssuer(ISSUER)
                    .withSubject(user.getLogin())
                    .withExpiresAt(expiraEm())
                    .sign(algorithm);

        } catch (JWTCreationException e){
            throw new RuntimeException("Erro ao gerar Token", e);
        }
    }

    public String getSubject(String token){
        try {
            var algorithm = Algorithm.HMAC256(TOKEN);
            return JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token)
                    .getSubject();

        } catch (JWTVerificationException exception){
            throw new RuntimeException("Erro ao gerar Token", exception);
        }
    }

    private Instant expiraEm(){
        return LocalDateTime.now().plusHours(3).toInstant(ZoneOffset.of("-03:00"));
    }

}
