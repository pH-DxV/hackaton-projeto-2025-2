package unitins.hackathon.projeto.service.impl;

import java.time.LocalDate;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import unitins.hackathon.projeto.dto.relatorio.RelatorioDTOResponse;
import unitins.hackathon.projeto.model.RegistroRacao;
import unitins.hackathon.projeto.model.SistemaAquaponico;
import unitins.hackathon.projeto.repository.RegistroRacaoRepository;
import unitins.hackathon.projeto.repository.SistemaAquaponicoRepository;
import unitins.hackathon.projeto.service.OtimizacaoService;
import unitins.hackathon.projeto.service.RelatorioService;

    @ApplicationScoped
public class RelatorioServiceImpl implements RelatorioService {

    @Inject
    SistemaAquaponicoRepository sistemaRepository;

    @Inject
    RegistroRacaoRepository registroRepository;

    @Inject
    OtimizacaoService otimizacaoService; 

    private final int PERIODO_RELATORIO_DIAS = 180; 
    private final int PERIODO_SUGESTAO_DIAS = 30;   
    private final double CUSTO_AGUA_TRADICIONAL_POR_LITRO = 0.01; 

    private SistemaAquaponico validarAcessoSistema(Long idSistema, String emailUsuario) {
        SistemaAquaponico sistema = sistemaRepository.findByIdOptional(idSistema)
            .orElseThrow(() -> new NotFoundException("Sistema não encontrado"));

        if (!sistema.usuario.email.equals(emailUsuario)) { 
            throw new ForbiddenException("Acesso negado: Este sistema não pertence a você.");
        }
        return sistema;
    }

    @Override
    public RelatorioDTOResponse gerarRelatorioSeisMeses(Long idSistema, String emailUsuario) {
        
        SistemaAquaponico sistema = validarAcessoSistema(idSistema, emailUsuario);

        LocalDate hoje = LocalDate.now();
        LocalDate dataInicioRelatorio = hoje.minusDays(PERIODO_RELATORIO_DIAS);
        LocalDate dataInicioSugestao = hoje.minusDays(PERIODO_SUGESTAO_DIAS);

        // --- CORREÇÃO AQUI ---
        // Trocamos 'find(...).list()' pelo método 'list()' direto
        List<RegistroRacao> registros6Meses = registroRepository.list(
            "sistema = ?1 and data >= ?2", sistema, dataInicioRelatorio
        );
        // --- FIM DA CORREÇÃO ---

        double custoTotalRacao = registros6Meses.stream()
                .mapToDouble(reg -> reg.getCustoReais())
                .sum();

        double litrosEconomizados = otimizacaoService.calcularEconomiaAgua(sistema, PERIODO_RELATORIO_DIAS);
        
        double economiaReaisAgua = litrosEconomizados * CUSTO_AGUA_TRADICIONAL_POR_LITRO;
        double balancoAguaVsRacao = economiaReaisAgua - custoTotalRacao;

        // --- CORREÇÃO AQUI ---
        // Trocamos 'find(...).list()' pelo método 'list()' direto
         List<RegistroRacao> registros30Dias = registroRepository.list(
            "sistema = ?1 and data >= ?2", sistema, dataInicioSugestao
        );
        // --- FIM DA CORREÇÃO ---
        
        List<String> sugestoes = otimizacaoService.gerarSugestoes(sistema, registros30Dias);

        return new RelatorioDTOResponse(
            sistema.getId(),
            sistema.nome,
            custoTotalRacao,
            litrosEconomizados,
            balancoAguaVsRacao,
            sugestoes
        );
    }
}