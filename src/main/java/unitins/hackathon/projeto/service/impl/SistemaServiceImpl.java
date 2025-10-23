package unitins.hackathon.projeto.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import unitins.hackathon.projeto.dto.sistema.SistemaDTORequest;
import unitins.hackathon.projeto.dto.sistema.SistemaDTOResponse;
import unitins.hackathon.projeto.model.SistemaAquaponico;
import unitins.hackathon.projeto.model.Usuario;
import unitins.hackathon.projeto.repository.SistemaAquaponicoRepository;
import unitins.hackathon.projeto.repository.UsuarioRepository;
import unitins.hackathon.projeto.service.SistemaService;

@ApplicationScoped
public class SistemaServiceImpl implements SistemaService {

    @Inject
    SistemaAquaponicoRepository sistemaRepository;

    @Inject
    UsuarioRepository usuarioRepository;

    // Método auxiliar para pegar o usuário (evita repetição de código)
    private Usuario getUsuarioLogado(String email) {
        return usuarioRepository.buscarPorEmail(email)
            .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
    }

    @Override
    @Transactional
    public SistemaDTOResponse cadastrar(SistemaDTORequest dto, String emailUsuario) {
        Usuario usuarioLogado = getUsuarioLogado(emailUsuario);
        
        SistemaAquaponico novoSistema = new SistemaAquaponico();
        novoSistema.nome = dto.nome();
        novoSistema.volumeTanqueLitros = dto.volumeTanqueLitros();
        novoSistema.areaCanteiroM2 = dto.areaCanteiroM2();
        novoSistema.usuario = usuarioLogado; // Associa o sistema ao dono

        sistemaRepository.persist(novoSistema);
        
        return SistemaDTOResponse.valueOf(novoSistema);
    }

    @Override
        public List<SistemaDTOResponse> listarPorUsuario(String emailUsuario) {
        Usuario usuarioLogado = getUsuarioLogado(emailUsuario);
    
        List<SistemaAquaponico> listaDeSistemas = sistemaRepository.buscarPorUsuario(usuarioLogado);
    
        // --- A CORREÇÃO ESTÁ AQUI ---
        // Converte a lista de Entidades (Model) para uma lista de DTOs (Response)
        return listaDeSistemas.stream()
            .map(sistema -> SistemaDTOResponse.valueOf(sistema)) // ou .map(SistemaDTOResponse::valueOf)
            .collect(Collectors.toList());
}

    @Override
    public SistemaDTOResponse buscarPorId(Long idSistema, String emailUsuario) {
        SistemaAquaponico sistema = sistemaRepository.findByIdOptional(idSistema)
            .orElseThrow(() -> new NotFoundException("Sistema não encontrado"));

        // !! VERIFICAÇÃO DE SEGURANÇA !!
        // Verifica se o email do dono do sistema é o mesmo do usuário logado
        if (!sistema.usuario.email.equals(emailUsuario)) {
            throw new ForbiddenException("Acesso negado: Este sistema não pertence a você.");
        }

        return SistemaDTOResponse.valueOf(sistema);
    }
}
