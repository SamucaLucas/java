package com.loja.auth2.servico; 
  
import com.loja.auth2.dto.*; 
import com.loja.auth2.entidade.Usuario; 
import com.loja.auth2.excecao.RecursoExistenteException; 
import com.loja.auth2.repositorio.UsuarioRepository; 
import com.loja.auth2.seguranca.JwtTokenProvider; 
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional; 
  
@Service 
public class AutenticacaoService { 
  
    private final UsuarioRepository repo; 
    private final PasswordEncoder encoder; 
    private final JwtTokenProvider tokenProvider; 
  
    public AutenticacaoService(UsuarioRepository repo, PasswordEncoder encoder, 
                               JwtTokenProvider tokenProvider) { 
        this.repo = repo; 
        this.encoder = encoder; 
        this.tokenProvider = tokenProvider; 
    } 
  
    @Transactional 
    public TokenDTO registrar(RegistroDTO dto) { 
        if (repo.existsByEmail(dto.email())) { 
            throw new RecursoExistenteException("E-mail já cadastrado."); 
        } 
        Usuario u = Usuario.builder() 
            .nome(dto.nome()) 
            .email(dto.email().toLowerCase().trim()) 
            .senhaHash(encoder.encode(dto.senha())) 
            .papel(Usuario.Papel.CLIENTE) 
            .build(); 
        u = repo.save(u); 
        String token = tokenProvider.gerarToken(u.getEmail(), u.getPapel().name()); 
        return TokenDTO.bearer(token, u.getNome(), u.getPapel().name()); 
    } 
  
    public TokenDTO autenticar(LoginDTO dto) { 
        Usuario u = repo.findByEmail(dto.email().toLowerCase().trim()) 
            .orElseThrow(() -> new RuntimeException("Credenciais inválidas")); 
        if (!encoder.matches(dto.senha(), u.getSenhaHash())) { 
            throw new RuntimeException("Credenciais inválidas"); 
        } 
        String token = tokenProvider.gerarToken(u.getEmail(), u.getPapel().name()); 
        return TokenDTO.bearer(token, u.getNome(), u.getPapel().name()); 
    } 
}