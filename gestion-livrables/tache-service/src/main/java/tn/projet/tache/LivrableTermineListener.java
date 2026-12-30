package tn.projet.tache;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/** Livrable terminé : la tâche correspondante est marquée terminée. */
@Component
public class LivrableTermineListener {
    private final TacheRepository taches;
    private final ObjectMapper mapper;

    public LivrableTermineListener(TacheRepository taches, ObjectMapper mapper) {
        this.taches = taches;
        this.mapper = mapper;
    }

    @KafkaListener(topics = "livrable-termine")
    public void recevoir(String message) throws JsonProcessingException {
        long tacheId = mapper.readTree(message).path("tacheId").asLong();
        taches.findById(tacheId).ifPresent(t -> {
            t.terminer();
            taches.save(t);
        });
    }
}
