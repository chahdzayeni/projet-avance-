package tn.projet.livrable.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tn.projet.livrable.service.*;

/** Consommateur : une tâche créée entraîne la création de son livrable. */
@Component
public class TacheListener {
    private final LivrableService service;
    private final ObjectMapper mapper;

    public TacheListener(LivrableService service, ObjectMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @KafkaListener(topics = "tache-creee")
    public void recevoir(String message) throws JsonProcessingException {
        service.creerSiAbsent(mapper.readValue(message, DemandeLivrable.class));
    }
}
