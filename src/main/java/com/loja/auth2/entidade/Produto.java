package com.loja.auth2.entidade; 
  
import jakarta.persistence.*; 
import lombok.*; 
import java.math.BigDecimal; 
import java.time.LocalDateTime; 
  
@Entity 
@Table(name = "produtos") 
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder 
public class Produto { 
  
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
  
    @Column(nullable = false, length = 160) 
    private String nome; 
  
    @Column(nullable = false, columnDefinition = "TEXT") 
    private String descricao; 
  
    @Column(nullable = false, precision = 10, scale = 2) 
    private BigDecimal preco; 
  
    @Column(nullable = false) 
    private Integer estoque; 
  
    @Column(name = "imagem_url", length = 500) 
    private String imagemUrl; 
  
    @ManyToOne(fetch = FetchType.LAZY, optional = false) 
    @JoinColumn(name = "categoria_id") 
    private Categoria categoria; 
  
    @Column(nullable = false) 
    private Boolean ativo; 
  
    @Column(name = "criado_em", nullable = false, updatable = false) 
    private LocalDateTime criadoEm; 
  
    @Column(name = "atualizado_em", nullable = false) 
    private LocalDateTime atualizadoEm; 
  
    @PrePersist 
    void prePersist() { 
        criadoEm = LocalDateTime.now(); 
        atualizadoEm = criadoEm; 
        if (ativo == null) ativo = true; 
    } 
  
    @PreUpdate 
    void preUpdate() { atualizadoEm = LocalDateTime.now(); } 
}