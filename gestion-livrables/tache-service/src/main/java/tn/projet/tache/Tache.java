package tn.projet.tache;

import jakarta.persistence.*;

@Entity
public class Tache {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long projetId;
    private String nom;
    private String nature;          // DEVELOPPEMENT, BUDGETISATION ou REDACTION
    private boolean versionnable;
    private boolean terminee;

    protected Tache() {}

    public Tache(Long projetId, String nom, String nature, boolean versionnable) {
        this.projetId = projetId;
        this.nom = nom;
        this.nature = nature;
        this.versionnable = versionnable;
    }

    public void terminer() { terminee = true; }

    public Long getId() { return id; }
    public Long getProjetId() { return projetId; }
    public String getNom() { return nom; }
    public String getNature() { return nature; }
    public boolean isVersionnable() { return versionnable; }
    public boolean isTerminee() { return terminee; }
}
