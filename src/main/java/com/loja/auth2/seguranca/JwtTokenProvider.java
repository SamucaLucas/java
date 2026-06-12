package com.loja.auth2.seguranca; 
  
import io.jsonwebtoken.Claims; 
import io.jsonwebtoken.Jwts; 
import io.jsonwebtoken.security.Keys; 
import org.springframework.beans.factory.annotation.Value; 
import org.springframework.stereotype.Component; 
  
import javax.crypto.SecretKey; 
import java.nio.charset.StandardCharsets; 
import java.util.Date; 
  
@Component 
public class JwtTokenProvider { 
  
    private final SecretKey chave; 
    private final long expiracaoMs; 
  
    public JwtTokenProvider(@Value("${app.jwt.secret}") String segredo, 
                            @Value("${app.jwt.expiracao-ms}") long expiracaoMs) { 
        this.chave = Keys.hmacShaKeyFor(segredo.getBytes(StandardCharsets.UTF_8)); 
        this.expiracaoMs = expiracaoMs; 
    } 
  
    public String gerarToken(String email, String papel) { 
        Date agora = new Date(); 
        Date expira = new Date(agora.getTime() + expiracaoMs); 
        return Jwts.builder() 
            .subject(email) 
            .claim("papel", papel) 
            .issuedAt(agora) 
            .expiration(expira) 
            .signWith(chave) 
            .compact(); 
    } 
  
    public Claims validar(String token) { 
        return Jwts.parser() 
            .verifyWith(chave) 
            .build() 
            .parseSignedClaims(token) 
            .getPayload(); 
    } 
  
    public String extrairEmail(String token) { 
        return validar(token).getSubject(); 
    } 
} 