package com.loja.auth2.dto; 
import jakarta.validation.constraints.*; 
import java.math.BigDecimal; 
  
public record ProdutoRequestDTO( 
    @NotBlank @Size(max = 160) String nome, 
    @NotBlank String descricao, 
    @NotNull @DecimalMin("0.0") BigDecimal preco, 
    @NotNull @Min(0) Integer estoque, 
    @Size(max = 500) String imagemUrl, 
    @NotNull Long categoriaId 
) {} 