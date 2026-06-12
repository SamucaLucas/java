package com.loja.auth2.dto; 
import jakarta.validation.constraints.*; 
  
public record RegistroDTO( 
    @NotBlank @Size(min = 2, max = 120) String nome, 
    @NotBlank @Email @Size(max = 160) String email, 
    @NotBlank @Size(min = 6, max = 100) String senha 
) {} 