package com.loja.auth2.dto; 
import jakarta.validation.constraints.*; 
  

  
public record TokenDTO(String token, String tipo, String nome, String papel) { 
    public static TokenDTO bearer(String token, String nome, String papel) { 
        return new TokenDTO(token, "Bearer", nome, papel); 
    } 
} 