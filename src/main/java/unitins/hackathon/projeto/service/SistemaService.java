package unitins.hackathon.projeto.service;

import java.util.List;

import unitins.hackathon.projeto.dto.sistema.SistemaDTORequest;
import unitins.hackathon.projeto.dto.sistema.SistemaDTOResponse;

public interface SistemaService {

    /**
     * Cadastra um novo sistema para o usuário logado.
     * @param dto Dados do novo sistema.
     * @param emailUsuario Email do usuário (vem do Token JWT).
     * @return O sistema que foi criado.
     */
    SistemaDTOResponse cadastrar(SistemaDTORequest dto, String emailUsuario);

    /**
     * Lista todos os sistemas pertencentes ao usuário logado.
     * @param emailUsuario Email do usuário (vem do Token JWT).
     * @return Uma lista de DTOs dos sistemas.
     */
    List<SistemaDTOResponse> listarPorUsuario(String emailUsuario);

    /**
     * Busca um sistema específico pelo ID, verificando se pertence ao usuário.
     * @param idSistema ID do sistema a ser buscado.
     * @param emailUsuario Email do usuário (vem do Token JWT).
     * @return O DTO do sistema.
     */
    SistemaDTOResponse buscarPorId(Long idSistema, String emailUsuario);
    
    // (Poderíamos adicionar 'atualizar' e 'deletar' aqui também)
}
