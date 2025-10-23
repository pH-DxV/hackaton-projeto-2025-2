package unitins.hackathon.projeto.repository;

import java.util.Optional;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import unitins.hackathon.projeto.model.Usuario;

@ApplicationScoped
public class UsuarioRepository implements PanacheRepository<Usuario> {

    /**
     * Busca um usuário pelo email.
     * @param email Email a ser buscado.
     * @return um Optional contendo o Usuario, se encontrado.
     */
    public Optional<Usuario> buscarPorEmail(String email){
        return find("email", email).firstResultOptional();
    }
}
