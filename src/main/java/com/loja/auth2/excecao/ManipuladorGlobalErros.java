package com.loja.auth2.excecao; 
  
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.MethodArgumentNotValidException; 
import org.springframework.web.bind.annotation.ExceptionHandler; 
import org.springframework.web.bind.annotation.RestControllerAdvice; 
  
import java.time.Instant; 
import java.util.HashMap; 
import java.util.Map; 
  
@RestControllerAdvice 
public class ManipuladorGlobalErros { 
  
    @ExceptionHandler(RecursoNaoEncontradoException.class) 
    public ResponseEntity<Map<String, Object>> 
naoEncontrado(RecursoNaoEncontradoException e) { 
        return resposta(HttpStatus.NOT_FOUND, e.getMessage()); 
    } 
  
    @ExceptionHandler(RecursoExistenteException.class) 
    public ResponseEntity<Map<String, Object>> conflito(RecursoExistenteException e) { 
        return resposta(HttpStatus.CONFLICT, e.getMessage()); 
    } 
  
    @ExceptionHandler(RegraNegocioException.class) 
    public ResponseEntity<Map<String, Object>> regraNegocio(RegraNegocioException e) { 
        return resposta(HttpStatus.UNPROCESSABLE_ENTITY, e.getMessage()); 
    } 
  
    @ExceptionHandler(MethodArgumentNotValidException.class) 
    public ResponseEntity<Map<String, Object>> 
validacao(MethodArgumentNotValidException e) { 
        Map<String, String> erros = new HashMap<>(); 
        e.getBindingResult().getFieldErrors().forEach(fe -> 
            erros.put(fe.getField(), fe.getDefaultMessage())); 
        Map<String, Object> corpo = new HashMap<>(); 
        corpo.put("status", 400); 
        corpo.put("timestamp", Instant.now().toString()); 
        corpo.put("erros", erros); 
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(corpo); 
    } 
  
    private ResponseEntity<Map<String, Object>> resposta(HttpStatus status, String msg) 
{ 
        Map<String, Object> corpo = new HashMap<>(); 
        corpo.put("status", status.value()); 
        corpo.put("timestamp", Instant.now().toString()); 
        corpo.put("mensagem", msg); 
        return ResponseEntity.status(status).body(corpo); 
    } 
} 