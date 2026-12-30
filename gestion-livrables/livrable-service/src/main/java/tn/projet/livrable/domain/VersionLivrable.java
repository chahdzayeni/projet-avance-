package tn.projet.livrable.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class VersionLivrable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private String description;
    private LocalDateTime dateCreation;

    protected VersionLivrable() {}

    VersionLivrable(String numero, String description) {   // créée seulement par Livrable
        this.numero = numero;
        this.description = description;
        this.dateCreation = LocalDateTime.now();
    }

    public String getNumero() { return numero; }
    public String getDescription() { return description; }
    public LocalDateTime getDateCreation() { return dateCreation; }
}
