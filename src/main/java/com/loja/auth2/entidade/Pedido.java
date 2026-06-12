package com.loja.auth2.entidade; 
  
import jakarta.persistence.*; 
import lombok.*; 
import java.math.BigDecimal; 
import java.time.LocalDateTime; 
import java.util.ArrayList; 
import java.util.List; 
  
@Entity 
@Table(name = "pedidos") 
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder 
public class Pedido { 
  
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
  
    @ManyToOne(fetch = FetchType.LAZY, optional = false) 
    @JoinColumn(name = "usuario_id") 
    private Usuario usuario; 
  
    @Column(nullable = false, precision = 10, scale = 2) 
    private BigDecimal total; 
  
    @Enumerated(EnumType.STRING) 
    @Column(nullable = false, length = 20) 
    private Status status; 
  
    @Column(name = "endereco_entrega", nullable = false, columnDefinition = "TEXT") 
    private String enderecoEntrega; 
  
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true) 
    @Builder.Default 
    private List<ItemPedido> itens = new ArrayList<>(); 
  
    @Column(name = "criado_em", nullable = false, updatable = false) 
    private LocalDateTime criadoEm; 
  
    @Column(name = "atualizado_em", nullable = false) 
    private LocalDateTime atualizadoEm; 
  
    @PrePersist 
    void prePersist() { 
        criadoEm = LocalDateTime.now(); 
        atualizadoEm = criadoEm; 
        if (status == null) status = Status.PENDENTE; 
    } 
  
    @PreUpdate 
    void preUpdate() { atualizadoEm = LocalDateTime.now(); } 
  
    public enum Status { PENDENTE, PAGO, ENVIADO, ENTREGUE, CANCELADO } 
}