package unitins.hackathon.projeto.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
// 2. Mude a herança de PanacheEntity para DefaultEntity
public class Usuario extends DefaultEntity { 

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<SistemaAquaponico> sistemas;
    
    // O 'id' e seus getters/setters são herdados de DefaultEntity
    // Não precisamos mais deles aqui.

    @Column(unique = true, nullable = false)
    public String email;

    @Column(nullable = false)
    public String senha; 

    @Column(nullable = false)
    public String perfil; 
}