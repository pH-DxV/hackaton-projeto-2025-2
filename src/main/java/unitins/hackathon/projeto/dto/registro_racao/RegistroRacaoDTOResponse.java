package unitins.hackathon.projeto.dto.registro_racao;

import java.time.LocalDate;

import unitins.hackathon.projeto.model.RegistroRacao;

public record RegistroRacaoDTOResponse(
    Long id,
    Long idSistema,
    LocalDate data,
    Double quantidadeGramas,
    Double custoReais
) {
    public static RegistroRacaoDTOResponse valueOf(RegistroRacao registro) {
        return new RegistroRacaoDTOResponse(
            registro.getId(),
            registro.getSistema().getId(), // Use getter para o sistema
            registro.getData(),          // Use getter para a data
            registro.getQuantidadeGramas(), // <-- A CORREÇÃO ESTÁ AQUI
            registro.getCustoReais()     // Use getter para o custo
        );
    }
}
