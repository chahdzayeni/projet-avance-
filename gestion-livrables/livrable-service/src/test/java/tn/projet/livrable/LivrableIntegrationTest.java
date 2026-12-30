package tn.projet.livrable;

import static org.junit.jupiter.api.Assertions.*;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.time.Duration;
import java.util.Map;
import net.devh.boot.grpc.client.autoconfigure.GrpcClientAutoConfiguration;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.apache.kafka.clients.consumer.Consumer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.kafka.test.utils.KafkaTestUtils;
import tn.projet.livrable.proto.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EmbeddedKafka(partitions = 1, topics = {"tache-creee", "livrable-termine", "tache-creee-erreur"})
@ImportAutoConfiguration(GrpcClientAutoConfiguration.class)
class LivrableIntegrationTest {
    @Autowired TestRestTemplate http;
    @Autowired KafkaTemplate<String, String> kafka;
    @Autowired EmbeddedKafkaBroker broker;
    @GrpcClient("test") LivrableRpcGrpc.LivrableRpcBlockingStub grpc;

    @Test void kafkaPuisGrpcPuisKafka() throws Exception {
        String message = "{\"tacheId\":10,\"projetId\":1,\"nom\":\"Appli\",\"nature\":\"DEVELOPPEMENT\",\"versionnable\":true}";
        kafka.send("tache-creee", message).get();
        kafka.send("tache-creee", message).get();            // doublon ignoré

        LivrableReply l = null;
        for (int i = 0; i < 100 && l == null; i++) {
            try { l = grpc.trouverParTache(TacheRequest.newBuilder().setTacheId(10).build()); }
            catch (StatusRuntimeException e) { Thread.sleep(200); }
        }
        assertNotNull(l);
        assertEquals("LOGICIEL", l.getType());
        IdRequest id = IdRequest.newBuilder().setId(l.getId()).build();
        var refus = assertThrows(StatusRuntimeException.class, () -> grpc.terminer(id));
        assertEquals(Status.Code.FAILED_PRECONDITION, refus.getStatus().getCode());

        grpc.completer(CompleterRequest.newBuilder().setId(l.getId())
            .setTechnologie("Spring Boot").setUrlDepot("http://git/x").build());
        grpc.ajouterVersion(VersionRequest.newBuilder().setId(l.getId()).setNumero("1.0").build());

        try (Consumer<String, String> c = new DefaultKafkaConsumerFactory<String, String>(
                KafkaTestUtils.consumerProps("verif", "true", broker),
                new org.apache.kafka.common.serialization.StringDeserializer(),
                new org.apache.kafka.common.serialization.StringDeserializer()).createConsumer()) {
            broker.consumeFromAnEmbeddedTopic(c, "livrable-termine");
            assertEquals("TERMINE", grpc.terminer(id).getEtat());
            var recu = KafkaTestUtils.getSingleRecord(c, "livrable-termine", Duration.ofSeconds(10));
            assertTrue(recu.value().contains("\"tacheId\":10"));
        }
        assertEquals(1, grpc.lister(Vide.getDefaultInstance()).getLivrablesList().stream()
            .filter(x -> x.getTacheId() == 10).count());
    }

    @Test void parcoursRestEtCodesErreur() {
        var demande = Map.of("nom", "Budget", "projetId", 1, "tacheId", 20,
            "nature", "BUDGETISATION", "versionnable", false);
        var cree = http.postForEntity("/livrables", demande, Map.class);
        assertEquals(HttpStatus.CREATED, cree.getStatusCode());
        String url = "/livrables/" + cree.getBody().get("id");
        assertEquals(HttpStatus.CONFLICT, http.postForEntity("/livrables", demande, Map.class).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, http.getForEntity("/livrables/999", Map.class).getStatusCode());
        var negatif = http.exchange(url + "/details", HttpMethod.PUT,
            new HttpEntity<>(Map.of("montant", -5)), Map.class);
        assertEquals(HttpStatus.BAD_REQUEST, negatif.getStatusCode());
        var ok = http.exchange(url + "/details", HttpMethod.PUT,
            new HttpEntity<>(Map.of("montant", 1500, "devise", "TND")), Map.class);
        assertEquals("1500", ((Map<?, ?>) ok.getBody().get("details")).get("montant"));
    }
}
