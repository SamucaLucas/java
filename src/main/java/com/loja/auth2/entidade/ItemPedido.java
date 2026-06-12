package com.loja.auth2.entidade; 
  
import jakarta.persistence.*; 
import lombok.*; 
import java.math.BigDecimal; 
  
@Entity 
@Table(name = "itens_pedido") 
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder 
public class ItemPedido { 
  
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
  
    @ManyToOne(fetch = FetchType.LAZY, optional = false) 
    @JoinColumn(name = "pedido_id") 
    private Pedido pedido; 
  
    @ManyToOne(fetch = FetchType.LAZY, optional = false) 
    @JoinColumn(name = "produto_id") 
    private Produto produto; 
  
    @Column(name = "nome_produto", nullable = false, length = 160) 
    private String nomeProduto; 
  
    @Column(name = "preco_unitario", nullable = false, precision = 10, scale = 2) 
    private BigDecimal precoUnitario; 
  
    @Column(nullable = false) 
    private Integer quantidade; 
  
    public BigDecimal getSubtotal() { 
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade)); 
    } 
} 