package unitins.hackathon.projeto.service;

import unitins.hackathon.projeto.dto.relatorio.RelatorioDTOResponse;

public interface RelatorioService {

    /**
     * Gera um relatório consolidado de 6 meses para um sistema específico.
     * @param idSistema O ID do sistema a ser analisado.
     * @param emailUsuario O email do usuário logado (para segurança).
     * @return Um DTO com todos os cálculos do relatório.
     */
    RelatorioDTOResponse gerarRelatorioSeisMeses(Long idSistema, String emailUsuario);
}
