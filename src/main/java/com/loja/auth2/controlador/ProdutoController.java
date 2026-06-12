package com.loja.auth2.controlador; 
  
import com.loja.auth2.dto.ProdutoDTO; 
import com.loja.auth2.servico.ProdutoService; 
import org.springframework.data.domain.Page; 
import org.springframework.data.domain.Pageable; 
import org.springframework.data.web.PageableDefault; 
import org.springframework.web.bind.annotation.*; 
  
@RestController 
@RequestMapping("/api/produtos") 
public class ProdutoController { 
  
    private final ProdutoService service; 
  
    public ProdutoController(ProdutoService service) { 
        this.service = service; 
    } 
  
    @GetMapping 
    public Page<ProdutoDTO> listar( 
            @RequestParam(required = false) String termo, 
            @RequestParam(required = false) String categoria, 
            @PageableDefault(size = 12) Pageable pageable) { 
        return service.listar(termo, categoria, pageable); 
    } 
  
    @GetMapping("/{id}") 
    public ProdutoDTO buscar(@PathVariable Long id) { 
        return service.buscarPorId(id); 
    } 
} 