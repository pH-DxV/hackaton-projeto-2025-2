package unitins.hackathon.projeto.dto.sistema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Dados que o usuário envia para criar ou atualizar um sistema
public record SistemaDTORequest(
    @NotBlank(message = "O nome do sistema é obrigatório")
    String nome,

    @NotNull(message = "O volume do tanque é obrigatório")
    @Positive(message = "O volume deve ser positivo")
    Double volumeTanqueLitros,

    @NotNull(message = "A área do canteiro é obrigatória")
    @Positive(message = "A área deve ser positiva")
    Double areaCanteiroM2
) {}