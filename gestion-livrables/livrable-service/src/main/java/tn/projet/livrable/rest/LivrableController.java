package tn.projet.livrable.rest;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.projet.livrable.domain.Details;
import tn.projet.livrable.service.*;

@RestController
@RequestMapping("/livrables")
public class LivrableController {
    private final LivrableService service;

    public LivrableController(LivrableService service) { this.service = service; }

    public record DemandeVersion(String numero, String description) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivrableVue creer(@RequestBody DemandeLivrable d) { return service.creer(d); }

    @GetMapping
    public List<LivrableVue> lister() { return service.lister(); }

    @GetMapping("/{id}")
    public LivrableVue trouver(@PathVariable Long id) { return service.trouver(id); }

    @GetMapping("/tache/{tacheId}")
    public LivrableVue parTache(@PathVariable Long tacheId) { return service.trouverParTache(tacheId); }

    @PutMapping("/{id}/details")
    public LivrableVue completer(@PathVariable Long id, @RequestBody Details d) {
        return service.completer(id, d);
    }

    @PostMapping("/{id}/versions")
    @ResponseStatus(HttpStatus.CREATED)
    public LivrableVue ajouterVersion(@PathVariable Long id, @RequestBody DemandeVersion v) {
        return service.ajouterVersion(id, v.numero(), v.description());
    }

    @PatchMapping("/{id}/terminer")
    public LivrableVue terminer(@PathVariable Long id) { return service.terminer(id); }
}
