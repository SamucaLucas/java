package com.loja.auth2.dto; 
import jakarta.validation.constraints.*; 
  

  
public record LoginDTO( 
    @NotBlank @Email String email, 
    @NotBlank String senha 
) {} 