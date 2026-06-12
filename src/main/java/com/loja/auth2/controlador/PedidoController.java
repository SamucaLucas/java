package com.loja.auth2.controlador; 
  
import com.loja.auth2.dto.CheckoutDTO; 
import com.loja.auth2.entidade.*; 
import com.loja.auth2.repositorio.PedidoRepository; 
import com.loja.auth2.servico.PedidoService; 
import jakarta.validation.Valid; 
import org.springframework.data.domain.Page; 
import org.springframework.data.domain.Pageable; 
import org.springframework.data.web.PageableDefault; 
import org.springframework.security.core.annotation.AuthenticationPrincipal; 
import org.springframework.web.bind.annotation.*; 
  
@RestController 
@RequestMapping("/api/pedidos") 
public class PedidoController { 
  
    private final PedidoService pedidoService; 
    private final PedidoRepository pedidoRepo; 
  
    public PedidoController(PedidoService pedidoService, PedidoRepository pedidoRepo) { 
        this.pedidoService = pedidoService; 
        this.pedidoRepo = pedidoRepo; 
    } 
  
    @PostMapping("/checkout") 
    public Pedido checkout(@AuthenticationPrincipal Usuario u, 
                           @Valid @RequestBody CheckoutDTO dto) { 
        return pedidoService.fazerCheckout(u, dto); 
    } 
  
    @GetMapping 
    public Page<Pedido> meusPedidos(@AuthenticationPrincipal Usuario u, 
                                     @PageableDefault(size = 10) Pageable p) { 
        return pedidoRepo.findByUsuarioIdOrderByCriadoEmDesc(u.getId(), p); 
    } 
} 