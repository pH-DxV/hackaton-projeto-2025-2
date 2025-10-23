package unitins.hackathon.projeto.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass // <-- Informa ao JPA que esta é uma classe base
public abstract class DefaultEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 'private' é uma boa prática aqui

    // Getters e Setters para o ID
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}