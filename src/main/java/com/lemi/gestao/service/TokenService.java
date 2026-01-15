package com.lemi.gestao.service;

import com.lemi.gestao.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class TokenService {

    // Em produção, isso deveria estar no application.properties
    // Mas para aprender, vamos deixar fixo aqui. Tem que ser uma chave GRANDE.
    private static final String SECRET_KEY = "LemiGastrobarSegurancaSuperSecretaParaAssinarTokens2026";

    private Key getKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUsername()) // Quem é o dono do token
                .claim("role", user.getRole().name()) // Guardamos a role dentro do token
                .setIssuedAt(new Date()) // Quando foi criado
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // Expira em 1 dia (ms)
                .signWith(getKey(), SignatureAlgorithm.HS256) // Assina digitalmente
                .compact();
    }

    public String validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject(); // Se estiver valido, retorna o username
        } catch (Exception e) {
            return null; // Token invalido ou expirado
        }
    }
}