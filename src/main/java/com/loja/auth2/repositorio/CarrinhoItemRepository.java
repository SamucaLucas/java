package com.loja.auth2.repositorio; 
  
import com.loja.auth2.entidade.CarrinhoItem; 
import org.springframework.data.jpa.repository.JpaRepository; 
import java.util.List; 
import java.util.Optional; 
  
public interface CarrinhoItemRepository extends JpaRepository<CarrinhoItem, Long> { 
    List<CarrinhoItem> findByUsuarioId(Long usuarioId); 
    Optional<CarrinhoItem> findByUsuarioIdAndProdutoId(Long usuarioId, Long produtoId); 
    void deleteByUsuarioId(Long usuarioId); 
} 