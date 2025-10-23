package unitins.hackathon.projeto.service;

import unitins.hackathon.projeto.dto.autenticacao.AutenticacaoDTORequest;
import unitins.hackathon.projeto.dto.autenticacao.AutenticacaoDTOResponse;
import unitins.hackathon.projeto.dto.autenticacao.CadastroDTORequest;

/**
 * Interface de serviço para operações de autenticação e gerenciamento de Usuário.
 * Define o contrato para a lógica de negócio.
 */
public interface UsuarioService {

    /**
     * Cadastra um novo usuário no sistema.
     * @param dto Dados de cadastro (email e senha).
     */
    void cadastrar(CadastroDTORequest dto);

    /**
     * Autentica um usuário existente.
     * @param dto Dados de autenticação (email e senha).
     * @return Um DTO de Resposta contendo o Token JWT.
     */
    AutenticacaoDTOResponse autenticar(AutenticacaoDTORequest dto);
}