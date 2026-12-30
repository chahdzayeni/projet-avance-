package tn.projet.tache;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.util.concurrent.TimeUnit;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;
import tn.projet.livrable.proto.LivrableReply;
import tn.projet.livrable.proto.LivrableRpcGrpc;
import tn.projet.livrable.proto.TacheRequest;

/** La même question posée au service livrable, en REST puis en gRPC. */
@Component
public class LivrableClient {
    private final RestClient rest;

    @GrpcClient("livrable")
    private LivrableRpcGrpc.LivrableRpcBlockingStub grpc;

    public LivrableClient(RestClient.Builder builder, @Value("${livrable.rest.url}") String url) {
        rest = builder.baseUrl(url).build();
    }

    private record Reponse(Long id, String nom, String type, String etat) {}

    public LivrableResume parRest(Long tacheId) {
        try {
            Reponse r = rest.get().uri("/livrables/tache/{id}", tacheId).retrieve().body(Reponse.class);
            return new LivrableResume(r.id(), r.nom(), r.type(), r.etat(), "rest");
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "pas encore de livrable");
        } catch (RestClientException e) {
            throw indisponible();
        }
    }

    public LivrableResume parGrpc(Long tacheId) {
        try {
            LivrableReply r = grpc.withDeadlineAfter(3, TimeUnit.SECONDS)
                .trouverParTache(TacheRequest.newBuilder().setTacheId(tacheId).build());
            return new LivrableResume(r.getId(), r.getNom(), r.getType(), r.getEtat(), "grpc");
        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == Status.Code.NOT_FOUND)
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "pas encore de livrable");
            throw indisponible();
        }
    }

    private ResponseStatusException indisponible() {
        return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "service livrable indisponible");
    }
}
