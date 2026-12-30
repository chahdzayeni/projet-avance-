package tn.projet.livrable.service;

import tn.projet.livrable.domain.NatureTache;

public record DemandeLivrable(String nom, Long projetId, Long tacheId,
                              NatureTache nature, boolean versionnable) {}
