package com.loja.auth2.controlador; 
  
import com.loja.auth2.dto.*; 
import com.loja.auth2.servico.AutenticacaoService; 
import jakarta.validation.Valid; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*; 
  
@RestController 
@RequestMapping("/api/auth") 
public class AutenticacaoController { 
  
    private final AutenticacaoService service; 
  
    public AutenticacaoController(AutenticacaoService service) { 
        this.service = service; 
    } 
  
    @PostMapping("/registrar") 
    public ResponseEntity<TokenDTO> registrar(@Valid @RequestBody RegistroDTO dto) { 
        return ResponseEntity.ok(service.registrar(dto)); 
    } 
  
    @PostMapping("/login") 
    public ResponseEntity<TokenDTO> login(@Valid @RequestBody LoginDTO dto) { 
        return ResponseEntity.ok(service.autenticar(dto)); 
    } 
} 