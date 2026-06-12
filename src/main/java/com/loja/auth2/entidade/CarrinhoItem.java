package com.loja.auth2.entidade; 
  
import jakarta.persistence.*; 
import lombok.*; 
  
@Entity 
@Table(name = "carrinho_itens", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", 
"produto_id"})) 
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder 
public class CarrinhoItem { 
  
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
  
    @ManyToOne(fetch = FetchType.LAZY, optional = false) 
    @JoinColumn(name = "usuario_id") 
    private Usuario usuario; 
  
    @ManyToOne(fetch = FetchType.LAZY, optional = false) 
    @JoinColumn(name = "produto_id") 
    private Produto produto; 
  
    @Column(nullable = false) 
    private Integer quantidade; 
} 