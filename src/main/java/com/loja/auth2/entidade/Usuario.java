package com.loja.auth2.entidade; 
  
import jakarta.persistence.*; 
import lombok.*; 
import java.time.LocalDateTime; 
  
@Entity 
@Table(name = "usuarios") 
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder 
public class Usuario { 
  
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
  
    @Column(nullable = false, length = 120) 
    private String nome; 
  
    @Column(nullable = false, unique = true, length = 160) 
    private String email; 
  
    @Column(name = "senha_hash", nullable = false) 
    private String senhaHash; 
  
    @Enumerated(EnumType.STRING) 
    @Column(nullable = false, length = 20) 
    private Papel papel; 
  
    @Column(name = "criado_em", nullable = false, updatable = false) 
    private LocalDateTime criadoEm; 
  
    @PrePersist 
    void prePersist() { 
        criadoEm = LocalDateTime.now(); 
        if (papel == null) papel = Papel.CLIENTE; 
    } 
  
    public enum Papel { CLIENTE, ADMIN } 
}