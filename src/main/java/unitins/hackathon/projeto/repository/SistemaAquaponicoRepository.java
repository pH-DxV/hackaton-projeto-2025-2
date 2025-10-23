package unitins.hackathon.projeto.repository;

import java.util.List;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import unitins.hackathon.projeto.model.SistemaAquaponico;
import unitins.hackathon.projeto.model.Usuario;

public class SistemaAquaponicoRepository implements PanacheRepository<SistemaAquaponico> {
    
    /**
     * Busca todos os sistemas que pertencem a um usuário específico.
     * @param usuario O usuário dono dos sistemas.
     * @return Uma lista de SistemaAquaponico.
     */
    public List<SistemaAquaponico> buscarPorUsuario(Usuario usuario) {
        return list("usuario", usuario);
    }
}
