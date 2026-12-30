package tn.projet.livrable.grpc;

import io.grpc.Status;
import net.devh.boot.grpc.server.advice.GrpcAdvice;
import net.devh.boot.grpc.server.advice.GrpcExceptionHandler;
import tn.projet.livrable.domain.RegleMetierException;
import tn.projet.livrable.service.LivrableIntrouvableException;

/** Traduit les exceptions métier en statuts gRPC. */
@GrpcAdvice
public class GestionErreursGrpc {
    @GrpcExceptionHandler(IllegalArgumentException.class)
    public Status invalide(IllegalArgumentException e) {
        return Status.INVALID_ARGUMENT.withDescription(e.getMessage());
    }

    @GrpcExceptionHandler(LivrableIntrouvableException.class)
    public Status introuvable(LivrableIntrouvableException e) {
        return Status.NOT_FOUND.withDescription(e.getMessage());
    }

    @GrpcExceptionHandler(RegleMetierException.class)
    public Status regle(RegleMetierException e) {
        return Status.FAILED_PRECONDITION.withDescription(e.getMessage());
    }
}
