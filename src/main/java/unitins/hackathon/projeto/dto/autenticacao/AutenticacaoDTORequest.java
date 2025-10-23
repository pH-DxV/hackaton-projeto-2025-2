package unitins.hackathon.projeto.dto.autenticacao;

import jakarta.validation.constraints.NotBlank;

public record AutenticacaoDTORequest(
    @NotBlank String email,
    @NotBlank String senha
) {}
