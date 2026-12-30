package tn.projet.livrable.domain;

/** Chaque nature de tâche impose un type de livrable. */
public enum NatureTache {
    DEVELOPPEMENT(TypeLivrable.LOGICIEL),
    BUDGETISATION(TypeLivrable.BUDGET),
    REDACTION(TypeLivrable.DOCUMENT);

    private final TypeLivrable typeLivrable;

    NatureTache(TypeLivrable typeLivrable) { this.typeLivrable = typeLivrable; }

    public TypeLivrable typeLivrable() { return typeLivrable; }
}
