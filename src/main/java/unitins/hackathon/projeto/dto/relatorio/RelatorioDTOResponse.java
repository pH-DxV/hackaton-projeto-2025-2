package unitins.hackathon.projeto.dto.relatorio;

import java.util.List;

public record RelatorioDTOResponse(
    Long idSistema,
    String nomeSistema,
    
    // Métricas de Custo
    Double custoTotalRacaoUltimos6Meses,
    
    // Métricas de Economia
    Double litrosAguaEconomizadosUltimos6Meses,
    Double economiaReaisAguaVsRacao, // O cálculo final que você pediu
    
    // Métricas de Otimização
    List<String> sugestoesOtimizacao
) {}