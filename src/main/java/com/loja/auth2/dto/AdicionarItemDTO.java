package com.loja.auth2.dto; 
import jakarta.validation.constraints.*; 
  
public record AdicionarItemDTO( 
    @NotNull Long produtoId, 
    @NotNull @Min(1) Integer quantidade 
) {} 
