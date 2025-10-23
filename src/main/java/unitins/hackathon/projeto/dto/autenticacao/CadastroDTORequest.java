package unitins.hackathon.projeto.dto.autenticacao;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CadastroDTORequest(
    @NotBlank(message = "Email não pode ser vazio") 
    @Email(message = "Email inválido") 
    String email,

    @NotBlank(message = "Senha não pode ser vazia") 
    @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres") 
    String senha
) {}