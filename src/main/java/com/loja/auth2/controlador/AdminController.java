package com.loja.auth2.controlador; 
  
import com.loja.auth2.dto.*; 
import com.loja.auth2.servico.ProdutoService; 
import jakarta.validation.Valid; 
import org.springframework.web.bind.annotation.*; 
  
@RestController 
@RequestMapping("/api/admin") 
public class AdminController { 
  
    private final ProdutoService produtoService; 
  
    public AdminController(ProdutoService produtoService) { 
        this.produtoService = produtoService; 
    } 
  
    @PostMapping("/produtos") 
    public ProdutoDTO criar(@Valid @RequestBody ProdutoRequestDTO dto) { 
        return produtoService.criar(dto); 
    } 
  
    @PutMapping("/produtos/{id}") 
    public ProdutoDTO atualizar(@PathVariable Long id, 
                                @Valid @RequestBody ProdutoRequestDTO dto) { 
        return produtoService.atualizar(id, dto); 
    } 
  
    @DeleteMapping("/produtos/{id}") 
    public void inativar(@PathVariable Long id) { 
        produtoService.inativar(id); 
    } 
} 
