package tn.projet.livrable.service;

/** Événement métier publié quand un livrable passe à TERMINE. */
public record LivrableTermine(Long livrableId, Long tacheId, Long projetId) {}
