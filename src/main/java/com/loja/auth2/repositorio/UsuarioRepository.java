package com.loja.auth2.repositorio; 
  
import com.loja.auth2.entidade.Usuario; 
import org.springframework.data.jpa.repository.JpaRepository; 
import java.util.Optional; 
  
public interface UsuarioRepository extends JpaRepository<Usuario, Long> { 
    Optional<Usuario> findByEmail(String email); 
    boolean existsByEmail(String email); 
} 