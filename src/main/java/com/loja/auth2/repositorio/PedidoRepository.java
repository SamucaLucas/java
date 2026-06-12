package com.loja.auth2.repositorio; 
  
import com.loja.auth2.entidade.Pedido; 
import org.springframework.data.domain.Page; 
import org.springframework.data.domain.Pageable; 
import org.springframework.data.jpa.repository.JpaRepository; 
  
public interface PedidoRepository extends JpaRepository<Pedido, Long> { 
    Page<Pedido> findByUsuarioIdOrderByCriadoEmDesc(Long usuarioId, Pageable pageable); 
} 