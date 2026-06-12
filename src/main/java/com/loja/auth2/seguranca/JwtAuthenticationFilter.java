package com.loja.auth2.seguranca; 
  
import com.loja.auth2.entidade.Usuario; 
import com.loja.auth2.repositorio.UsuarioRepository; 
import io.jsonwebtoken.JwtException; 
import jakarta.servlet.FilterChain; 
import jakarta.servlet.ServletException; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse; 
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; 
import org.springframework.security.core.authority.SimpleGrantedAuthority; 
import org.springframework.security.core.context.SecurityContextHolder; 
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource; 
import org.springframework.stereotype.Component; 
import org.springframework.web.filter.OncePerRequestFilter; 
  
import java.io.IOException; 
import java.util.List; 
import java.util.Optional; 
  
@Component 
public class JwtAuthenticationFilter extends OncePerRequestFilter { 
  
    private final JwtTokenProvider tokenProvider; 
    private final UsuarioRepository usuarioRepository; 
  
    public JwtAuthenticationFilter(JwtTokenProvider tokenProvider, 
                                   UsuarioRepository usuarioRepository) { 
        this.tokenProvider = tokenProvider; 
        this.usuarioRepository = usuarioRepository; 
    } 
  
    @Override 
    protected void doFilterInternal(HttpServletRequest req, 
                                    HttpServletResponse res, 
                                    FilterChain chain) throws ServletException, 
IOException { 
        String header = req.getHeader("Authorization"); 
        if (header != null && header.startsWith("Bearer ")) { 
            String token = header.substring(7); 
            try { 
                String email = tokenProvider.extrairEmail(token); 
                Optional<Usuario> opt = usuarioRepository.findByEmail(email); 
                if (opt.isPresent() && 
SecurityContextHolder.getContext().getAuthentication() == null) { 
                    Usuario u = opt.get(); 
                    var authorities = List.of(new SimpleGrantedAuthority("ROLE_" + 
u.getPapel().name())); 
                    var auth = new UsernamePasswordAuthenticationToken(u, null, 
authorities); 
                    auth.setDetails(new 
WebAuthenticationDetailsSource().buildDetails(req)); 
                    SecurityContextHolder.getContext().setAuthentication(auth); 
                } 
            } catch (JwtException ignored) { 
                // Token inválido: deixamos a requisição seguir sem autenticação. 
                // O Spring Security bloqueará se o endpoint exigir auth. 
            } 
        } 
        chain.doFilter(req, res); 
    } 
}