package unitins.hackathon.projeto.dto.sistema;

import unitins.hackathon.projeto.model.SistemaAquaponico;

public record SistemaDTOResponse(
    Long id,
    String nome,
    Double volumeTanqueLitros,
    Double areaCanteiroM2,
    Long idUsuario // Apenas o ID do dono, para referência
) {
    // Método "construtor" estático (Factory Method)
    // Facilita a conversão da Entidade (Model) para o DTO (Response)
    public static SistemaDTOResponse valueOf(SistemaAquaponico sistema) {
        return new SistemaDTOResponse(
            sistema.getId(), 
            sistema.nome, 
            sistema.volumeTanqueLitros, 
            sistema.areaCanteiroM2,
            sistema.usuario.getId()
        );
    }
}