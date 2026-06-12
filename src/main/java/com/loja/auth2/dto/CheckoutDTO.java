package com.loja.auth2.dto; 
import jakarta.validation.constraints.*; 
  

  
public record CheckoutDTO( 
    @NotBlank @Size(min = 10, max = 500) String enderecoEntrega 
) {}  
    