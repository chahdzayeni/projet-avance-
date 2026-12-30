package tn.projet.livrable.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;
import tn.projet.livrable.domain.RegleMetierException;

@Configuration
public class KafkaConfig {
    /** Un message en échec est mis de côté dans tache-creee-erreur au lieu d'être perdu. */
    @Bean
    public DefaultErrorHandler gestionErreurs(KafkaTemplate<String, String> kafka) {
        var recuperateur = new DeadLetterPublishingRecoverer(kafka,
            (record, e) -> new TopicPartition(record.topic() + "-erreur", -1));
        var handler = new DefaultErrorHandler(recuperateur, new FixedBackOff(1000L, 3));
        // inutile de réessayer un message invalide
        handler.addNotRetryableExceptions(JsonProcessingException.class,
            IllegalArgumentException.class, RegleMetierException.class);
        return handler;
    }
}
