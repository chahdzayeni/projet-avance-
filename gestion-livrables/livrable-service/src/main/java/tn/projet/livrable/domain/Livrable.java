package tn.projet.livrable.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Racine de l'agrégat : toutes les règles métier passent par elle. */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Livrable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private Long projetId;
    @Column(unique = true, nullable = false)
    private Long tacheId;               // un seul livrable par tâche
    @Enumerated(EnumType.STRING)
    private TypeLivrable type;
    @Enumerated(EnumType.STRING)
    private Etat etat = Etat.NON_TERMINE;
    private boolean versionnable;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "livrable_id")
    @OrderBy("id")
    private List<VersionLivrable> versions = new ArrayList<>();

    protected Livrable() {}             // exigé par JPA

    /** Factory : la nature de la tâche choisit la sous-classe. */
    public static Livrable creer(String nom, Long projetId, Long tacheId,
                                 NatureTache nature, boolean versionnable) {
        if (nom == null || nom.isBlank()) throw new IllegalArgumentException("le nom est obligatoire");
        if (projetId == null || projetId <= 0) throw new IllegalArgumentException("projetId est obligatoire");
        if (tacheId == null || tacheId <= 0) throw new IllegalArgumentException("tacheId est obligatoire");
        if (nature == null) throw new IllegalArgumentException("la nature de la tâche est obligatoire");
        Livrable l = switch (nature.typeLivrable()) {
            case LOGICIEL -> new LivrableLogiciel();
            case BUDGET -> new LivrableBudget();
            case DOCUMENT -> new LivrableDocument();
        };
        l.nom = nom.trim();
        l.projetId = projetId;
        l.tacheId = tacheId;
        l.type = nature.typeLivrable();
        l.versionnable = versionnable;
        return l;
    }

    public void completer(Details d) {
        verifierModifiable();
        appliquer(d);
    }

    public void ajouterVersion(String numero, String description) {
        verifierModifiable();
        if (!versionnable) throw new RegleMetierException("ce livrable n'est pas versionnable");
        if (numero == null || numero.isBlank()) throw new IllegalArgumentException("le numéro de version est obligatoire");
        if (versions.stream().anyMatch(v -> v.getNumero().equals(numero)))
            throw new RegleMetierException("la version " + numero + " existe déjà");
        versions.add(new VersionLivrable(numero, description));
    }

    public void terminer() {
        verifierModifiable();
        List<String> manquants = champsManquants();
        if (!manquants.isEmpty())
            throw new RegleMetierException("impossible de terminer, champs manquants : " + String.join(", ", manquants));
        if (versionnable && versions.isEmpty())
            throw new RegleMetierException("un livrable versionnable doit avoir au moins une version");
        etat = Etat.TERMINE;
    }

    private void verifierModifiable() {
        if (etat == Etat.TERMINE) throw new RegleMetierException("le livrable est déjà terminé");
    }

    // Chaque type définit ses propres données et contraintes (polymorphisme)
    protected abstract void appliquer(Details d);
    protected abstract List<String> champsManquants();
    protected abstract Map<String, Object> valeurs();

    /** Détails renseignés, pour les réponses REST et gRPC. */
    public Map<String, String> details() {
        Map<String, String> m = new LinkedHashMap<>();
        valeurs().forEach((k, v) -> { if (v != null) m.put(k, v.toString()); });
        return m;
    }

    protected static boolean vide(String s) { return s == null || s.isBlank(); }

    protected static void refuser(String champ, Object valeur) {
        if (valeur != null && !valeur.toString().isBlank())
            throw new IllegalArgumentException("champ non autorisé pour ce type de livrable : " + champ);
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public Long getProjetId() { return projetId; }
    public Long getTacheId() { return tacheId; }
    public TypeLivrable getType() { return type; }
    public Etat getEtat() { return etat; }
    public boolean isVersionnable() { return versionnable; }
    public List<VersionLivrable> getVersions() { return List.copyOf(versions); }
}
