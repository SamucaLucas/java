package com.loja.auth2.dto; 
import java.math.BigDecimal; 
  
public record ProdutoDTO( 
    Long id, 
    String nome, 
    String descricao, 
    BigDecimal preco, 
    Integer estoque, 
    String imagemUrl, 
    Long categoriaId, 
    String categoriaNome, 
    Boolean ativo 
) {} 