package com.loja.auth2.controlador; 
  
import com.loja.auth2.dto.AdicionarItemDTO; 
import com.loja.auth2.entidade.*; 
import com.loja.auth2.repositorio.*; 
import jakarta.validation.Valid; 
import org.springframework.security.core.annotation.AuthenticationPrincipal; 
import org.springframework.web.bind.annotation.*; 
  
import java.util.List; 
  
@RestController 
@RequestMapping("/api/carrinho") 
public class CarrinhoController { 
  
    private final CarrinhoItemRepository carrinhoRepo; 
    private final ProdutoRepository produtoRepo; 
  
    public CarrinhoController(CarrinhoItemRepository carrinhoRepo, 
                              ProdutoRepository produtoRepo) { 
        this.carrinhoRepo = carrinhoRepo; 
        this.produtoRepo = produtoRepo; 
    } 
  
    @GetMapping 
    public List<CarrinhoItem> listar(@AuthenticationPrincipal Usuario usuario) { 
        return carrinhoRepo.findByUsuarioId(usuario.getId()); 
    } 
  
    @PostMapping("/itens") 
    public CarrinhoItem adicionar(@AuthenticationPrincipal Usuario usuario, 
                                   @Valid @RequestBody AdicionarItemDTO dto) { 
        Produto produto = produtoRepo.findById(dto.produtoId()).orElseThrow(); 
        CarrinhoItem item = carrinhoRepo 
            .findByUsuarioIdAndProdutoId(usuario.getId(), dto.produtoId()) 
            .orElseGet(() -> CarrinhoItem.builder() 
                .usuario(usuario).produto(produto).quantidade(0).build()); 
        item.setQuantidade(item.getQuantidade() + dto.quantidade()); 
        return carrinhoRepo.save(item); 
    } 
  
    @DeleteMapping("/itens/{id}") 
    public void remover(@PathVariable Long id) { 
        carrinhoRepo.deleteById(id); 
    } 
} 