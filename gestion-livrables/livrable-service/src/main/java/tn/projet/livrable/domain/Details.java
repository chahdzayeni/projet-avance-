package tn.projet.livrable.domain;

import java.math.BigDecimal;

/** Informations propres à un type ; un champ null n'est pas modifié. */
public record Details(String technologie, String urlDepot, BigDecimal montant,
                      String devise, String format, String urlFichier) {}
