package unitins.hackathon.projeto.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "registros_racao")
public class RegistroRacao extends DefaultEntity {
    
    @Column(nullable = false)
    private LocalDate data; // Privado

    @Column(nullable = false)
    private Double quantidadeGramas; // Privado

    @Column(nullable = false)
    private Double custoReais; // Privado

    // Muitos registros pertencem a Um sistema
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sistema", nullable = false)
    private SistemaAquaponico sistema; // Privado

    // --- GETTERS E SETTERS ---
    // (O erro acontece pela falta destes métodos)

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Double getQuantidadeGramas() {
        return quantidadeGramas;
    }

    public void setQuantidadeGramas(Double quantidadeGramas) {
        this.quantidadeGramas = quantidadeGramas;
    }

    public Double getCustoReais() {
        return custoReais;
    }

    public void setCustoReais(Double custoReais) {
        this.custoReais = custoReais;
    }

    public SistemaAquaponico getSistema() {
        return sistema;
    }

    public void setSistema(SistemaAquaponico sistema) {
        this.sistema = sistema;
    }
}