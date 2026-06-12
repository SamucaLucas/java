package com.loja.auth2.repositorio; 
  
import com.loja.auth2.entidade.Produto; 
import org.springframework.data.domain.Page; 
import org.springframework.data.domain.Pageable; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.data.jpa.repository.Query; 
import org.springframework.data.repository.query.Param; 
  
public interface ProdutoRepository extends JpaRepository<Produto, Long> { 
  
    Page<Produto> findByAtivoTrue(Pageable pageable); 
  
    @Query(""" 
        SELECT p FROM Produto p 
        WHERE p.ativo = true 
          AND (:termo IS NULL OR LOWER(p.nome) LIKE LOWER(CONCAT('%', CAST(:termo AS string), '%'))) 
          AND (:categoriaSlug IS NULL OR p.categoria.slug = :categoriaSlug) 
        """) 
    Page<Produto> buscar(@Param("termo") String termo, 
                        @Param("categoriaSlug") String categoriaSlug, 
                        Pageable pageable); 
}