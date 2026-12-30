package tn.projet.livrable.service;

import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.projet.livrable.domain.*;
import tn.projet.livrable.repository.LivrableRepository;

/** Cas d'utilisation, partagés par REST, gRPC et Kafka. */
@Service
@Transactional
public class LivrableService {
    private final LivrableRepository livrables;
    private final ApplicationEventPublisher evenements;

    public LivrableService(LivrableRepository livrables, ApplicationEventPublisher evenements) {
        this.livrables = livrables;
        this.evenements = evenements;
    }

    public LivrableVue creer(DemandeLivrable d) {
        Livrable l = Livrable.creer(d.nom(), d.projetId(), d.tacheId(), d.nature(), d.versionnable());
        if (livrables.existsByTacheId(d.tacheId()))
            throw new RegleMetierException("la tâche " + d.tacheId() + " a déjà un livrable");
        return LivrableVue.de(livrables.save(l));
    }

    /** Idempotent : un message Kafka reçu deux fois ne crée qu'un livrable. */
    public void creerSiAbsent(DemandeLivrable d) {
        if (d.tacheId() == null || !livrables.existsByTacheId(d.tacheId())) creer(d);
    }

    @Transactional(readOnly = true)
    public List<LivrableVue> lister() {
        return livrables.findAll().stream().map(LivrableVue::de).toList();
    }

    @Transactional(readOnly = true)
    public LivrableVue trouver(Long id) { return LivrableVue.de(charger(id)); }

    @Transactional(readOnly = true)
    public LivrableVue trouverParTache(Long tacheId) {
        return livrables.findByTacheId(tacheId).map(LivrableVue::de).orElseThrow(() ->
            new LivrableIntrouvableException("aucun livrable pour la tâche " + tacheId));
    }

    public LivrableVue completer(Long id, Details details) {
        Livrable l = charger(id);
        l.completer(details);
        return LivrableVue.de(l);
    }

    public LivrableVue ajouterVersion(Long id, String numero, String description) {
        Livrable l = charger(id);
        l.ajouterVersion(numero, description);
        return LivrableVue.de(l);
    }

    public LivrableVue terminer(Long id) {
        Livrable l = charger(id);
        l.terminer();
        evenements.publishEvent(new LivrableTermine(l.getId(), l.getTacheId(), l.getProjetId()));
        return LivrableVue.de(l);
    }

    private Livrable charger(Long id) {
        return livrables.findById(id).orElseThrow(() ->
            new LivrableIntrouvableException("livrable " + id + " introuvable"));
    }
}
