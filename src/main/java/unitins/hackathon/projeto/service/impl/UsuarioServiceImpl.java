package unitins.hackathon.projeto.service.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import unitins.hackathon.projeto.dto.autenticacao.AutenticacaoDTORequest;
import unitins.hackathon.projeto.dto.autenticacao.AutenticacaoDTOResponse;
import unitins.hackathon.projeto.dto.autenticacao.CadastroDTORequest;
import unitins.hackathon.projeto.model.Usuario;
import unitins.hackathon.projeto.repository.UsuarioRepository;
import unitins.hackathon.projeto.security.SenhaService;
import unitins.hackathon.projeto.service.TokenService;
import unitins.hackathon.projeto.service.UsuarioService;

@ApplicationScoped
public class UsuarioServiceImpl implements UsuarioService {

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    SenhaService senhaService;

    @Inject
    TokenService tokenService;

    @Override
    @Transactional
    public void cadastrar(CadastroDTORequest dto) {
        if (usuarioRepository.buscarPorEmail(dto.email()).isPresent()) {
            throw new BadRequestException("Este email já está em uso.");
        }
        
        Usuario novoUsuario = new Usuario();
        novoUsuario.email = dto.email();
        novoUsuario.senha = senhaService.gerarHash(dto.senha()); 
        novoUsuario.perfil = "USUARIO";
        
        usuarioRepository.persist(novoUsuario);
    }

    @Override
    public AutenticacaoDTOResponse autenticar(AutenticacaoDTORequest dto) {
        Usuario usuario = usuarioRepository.buscarPorEmail(dto.email())
            .orElseThrow(() -> new BadRequestException("Email ou senha inválidos"));

        if (!senhaService.verificar(dto.senha(), usuario.senha)) {
            throw new BadRequestException("Email ou senha inválidos");
        }

        String token = tokenService.gerarToken(usuario);
        return new AutenticacaoDTOResponse(token, usuario.email);
    }
}
