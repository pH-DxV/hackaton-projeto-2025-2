package unitins.hackathon.projeto.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sistemas_aquaponicos")
public class SistemaAquaponico extends DefaultEntity {
    
    @Column(nullable = false)
    public String nome; // Ex: "Sistema do Quintal", "Produção Fazenda"

    @Column(nullable = false)
    public Double volumeTanqueLitros; // Dado obrigatório que você definiu

    @Column(nullable = false)
    public Double areaCanteiroM2; // Dado obrigatório que você definiu

    // --- O Relacionamento ---
    // Muitos sistemas podem pertencer a Um usuário.
    @ManyToOne(fetch = FetchType.LAZY) // LAZY = Só carrega o usuário do banco se pedirmos (boa prática)
    @JoinColumn(name = "id_usuario", nullable = false)
    public Usuario usuario; 

    @OneToMany(mappedBy = "sistema", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<RegistroRacao> registrosRacao;
}