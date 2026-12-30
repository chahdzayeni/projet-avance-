package tn.projet.livrable.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import tn.projet.livrable.service.LivrableTermine;

/** Producteur : publie l'événement seulement après la validation en base. */
@Component
public class LivrableProducteur {
    private static final Logger log = LoggerFactory.getLogger(LivrableProducteur.class);
    private final KafkaTemplate<String, String> kafka;
    private final ObjectMapper mapper;

    public LivrableProducteur(KafkaTemplate<String, String> kafka, ObjectMapper mapper) {
        this.kafka = kafka;
        this.mapper = mapper;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publier(LivrableTermine e) throws JsonProcessingException {
        kafka.send("livrable-termine", e.livrableId().toString(), mapper.writeValueAsString(e))
             .whenComplete((ok, erreur) -> {
                 if (erreur != null) log.error("événement non publié : {}", e, erreur);
             });
    }
}
