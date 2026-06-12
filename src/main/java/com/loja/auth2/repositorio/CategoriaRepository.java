package com.loja.auth2.repositorio; 
  
import com.loja.auth2.entidade.Categoria; 
import org.springframework.data.jpa.repository.JpaRepository; 
import java.util.Optional; 
  
public interface CategoriaRepository extends JpaRepository<Categoria, Long> { 
    Optional<Categoria> findBySlug(String slug); 
} 