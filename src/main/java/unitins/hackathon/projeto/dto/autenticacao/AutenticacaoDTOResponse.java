package unitins.hackathon.projeto.dto.autenticacao;

public record AutenticacaoDTOResponse(
    String token,
    String email
) {}