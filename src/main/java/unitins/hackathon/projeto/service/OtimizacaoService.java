package unitins.hackathon.projeto.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import unitins.hackathon.projeto.model.RegistroRacao;
import unitins.hackathon.projeto.model.SistemaAquaponico;

@ApplicationScoped
public class OtimizacaoService {

    // ... (Constantes não mudam) ...
    public static final double GASTO_AGUA_TRADICIONAL_L_M2_DIA = 20.0;
    public static final double GASTO_AGUA_AQUAPONIA_L_M2_DIA = 1.0;
    public static final double RACAO_IDEAL_G_M2_DIA = 45.0;

    public Double calcularEconomiaAgua(SistemaAquaponico sistema, long diasPeriodo) {
        // Aqui usamos os campos do Sistema (assumindo que são public ou têm getters)
        double area = sistema.areaCanteiroM2; 
        double gastoTradicional = area * GASTO_AGUA_TRADICIONAL_L_M2_DIA * diasPeriodo;
        double gastoAquaponia = area * GASTO_AGUA_AQUAPONIA_L_M2_DIA * diasPeriodo;
        
        return gastoTradicional - gastoAquaponia;
    }

    public List<String> gerarSugestoes(SistemaAquaponico sistema, List<RegistroRacao> registrosRacaoUltimos30Dias) {
        List<String> sugestoes = new ArrayList<>();

        if (sistema.areaCanteiroM2 == 0) { // Assumindo 'areaCanteiroM2' public
            return sugestoes;
        }

        double taxaRacaoOtima = sistema.areaCanteiroM2 * RACAO_IDEAL_G_M2_DIA;

        // --- A CORREÇÃO ESTÁ AQUI ---
        double totalRacaoGramas30d = registrosRacaoUltimos30Dias.stream()
                .mapToDouble(reg -> reg.getQuantidadeGramas()) // Use o getter
                .sum();
        
        if (registrosRacaoUltimos30Dias.isEmpty()) {
             sugestoes.add("Registre sua alimentação diária para receber sugestões de otimização.");
             return sugestoes;
        }
        
        double taxaRacaoReal = totalRacaoGramas30d / 30.0;

        double proporcao = taxaRacaoReal / taxaRacaoOtima;

        if (proporcao > 1.25) {
            sugestoes.add(String.format(
                "OTIMIZAÇÃO: Você está alimentando %.0fg/dia, mas suas plantas (%.1f m²) só precisam de %.0fg/dia. " +
                "Considere reduzir a ração ou aumentar sua área de cultivo para %.1f m² para evitar acúmulo de amônia.",
                taxaRacaoReal, sistema.areaCanteiroM2, taxaRacaoOtima, (taxaRacaoReal / RACAO_IDEAL_G_M2_DIA)
            ));
        } else if (proporcao < 0.75) {
             sugestoes.add(String.format(
                "OPORTUNIDADE: Suas plantas (%.1f m²) poderiam sustentar mais peixes. " +
                "Você pode aumentar a alimentação (e a biomassa de peixes) até %.0fg/dia para maximizar sua produção.",
                sistema.areaCanteiroM2, taxaRacaoOtima
            ));
        } else {
            sugestoes.add("Parabéns! Seu sistema parece estar bem equilibrado (Ração vs. Plantas).");
        }

        return sugestoes;
    }
}