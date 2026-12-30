package tn.projet.tache;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/** Service voisin simplifié : il sert à démontrer la communication avec les livrables. */
@RestController
@RequestMapping("/taches")
public class TacheController {
    private static final Set<String> NATURES = Set.of("DEVELOPPEMENT", "BUDGETISATION", "REDACTION");

    private final TacheRepository taches;
    private final KafkaTemplate<String, String> kafka;
    private final ObjectMapper mapper;
    private final LivrableClient livrables;

    public TacheController(TacheRepository taches, KafkaTemplate<String, String> kafka,
                           ObjectMapper mapper, LivrableClient livrables) {
        this.taches = taches;
        this.kafka = kafka;
        this.mapper = mapper;
        this.livrables = livrables;
    }

    public record DemandeTache(Long projetId, String nom, String nature, boolean versionnable) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tache creer(@RequestBody DemandeTache d) throws JsonProcessingException {
        if (d.projetId() == null || d.projetId() <= 0 || d.nom() == null || d.nom().isBlank()
                || d.nature() == null || !NATURES.contains(d.nature()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "projetId, nom et nature (" + NATURES + ") sont obligatoires");
        Tache t = taches.save(new Tache(d.projetId(), d.nom(), d.nature(), d.versionnable()));
        kafka.send("tache-creee", t.getId().toString(), mapper.writeValueAsString(Map.of(
            "tacheId", t.getId(), "projetId", t.getProjetId(), "nom", t.getNom(),
            "nature", t.getNature(), "versionnable", t.isVersionnable())));
        return t;
    }

    @GetMapping
    public List<Tache> lister() { return taches.findAll(); }

    /** Lecture synchrone du livrable : ?protocole=rest (défaut) ou grpc. */
    @GetMapping("/{id}/livrable")
    public LivrableResume livrable(@PathVariable Long id,
                                   @RequestParam(defaultValue = "rest") String protocole) {
        return switch (protocole) {
            case "rest" -> livrables.parRest(id);
            case "grpc" -> livrables.parGrpc(id);
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "protocole : rest ou grpc");
        };
    }
}
