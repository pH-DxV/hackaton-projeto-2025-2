package unitins.hackathon.projeto.service;

import java.util.HashSet;
import java.util.List;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import unitins.hackathon.projeto.model.Usuario;

@ApplicationScoped
public class TokenService {
    
    /**
     * Gera um Token JWT para um usuário autenticado.
     * @param usuario O usuário que acabou de logar.
     * @return Uma string de Token JWT.
     */
    public String gerarToken(Usuario usuario) {
        return Jwt.issuer("aquaponia-api") 
                  .subject(usuario.email) 
                  .groups(new HashSet<>(List.of(usuario.perfil))) 
                  .expiresIn(7200) // 2 horas
                  .sign();
    }
}