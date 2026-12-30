package tn.projet.livrable.service;

import java.util.List;
import java.util.Map;
import tn.projet.livrable.domain.*;

/** DTO renvoyé à l'extérieur : l'entité JPA n'est jamais exposée. */
public record LivrableVue(Long id, String nom, Long projetId, Long tacheId, TypeLivrable type,
                          Etat etat, boolean versionnable, Map<String, String> details,
                          List<String> versions) {
    static LivrableVue de(Livrable l) {
        return new LivrableVue(l.getId(), l.getNom(), l.getProjetId(), l.getTacheId(), l.getType(),
            l.getEtat(), l.isVersionnable(), l.details(),
            l.getVersions().stream().map(VersionLivrable::getNumero).toList());
    }
}
