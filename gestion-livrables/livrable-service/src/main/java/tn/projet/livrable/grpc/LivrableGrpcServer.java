package tn.projet.livrable.grpc;

import io.grpc.stub.StreamObserver;
import java.math.BigDecimal;
import net.devh.boot.grpc.server.service.GrpcService;
import tn.projet.livrable.domain.Details;
import tn.projet.livrable.domain.NatureTache;
import tn.projet.livrable.proto.*;
import tn.projet.livrable.service.*;

/** Mêmes cas d'utilisation que REST, exposés en gRPC. */
@GrpcService
public class LivrableGrpcServer extends LivrableRpcGrpc.LivrableRpcImplBase {
    private final LivrableService service;

    public LivrableGrpcServer(LivrableService service) { this.service = service; }

    @Override
    public void creer(CreerRequest r, StreamObserver<LivrableReply> out) {
        NatureTache nature = r.getNature().isBlank() ? null : NatureTache.valueOf(r.getNature());
        repondre(out, service.creer(new DemandeLivrable(r.getNom(), r.getProjetId(), r.getTacheId(),
            nature, r.getVersionnable())));
    }

    @Override
    public void trouver(IdRequest r, StreamObserver<LivrableReply> out) {
        repondre(out, service.trouver(r.getId()));
    }

    @Override
    public void trouverParTache(TacheRequest r, StreamObserver<LivrableReply> out) {
        repondre(out, service.trouverParTache(r.getTacheId()));
    }

    @Override
    public void lister(Vide r, StreamObserver<ListeReply> out) {
        ListeReply.Builder liste = ListeReply.newBuilder();
        service.lister().forEach(v -> liste.addLivrables(versProto(v)));
        out.onNext(liste.build());
        out.onCompleted();
    }

    @Override
    public void completer(CompleterRequest r, StreamObserver<LivrableReply> out) {
        BigDecimal montant = r.getMontant().isBlank() ? null : new BigDecimal(r.getMontant());
        repondre(out, service.completer(r.getId(), new Details(r.getTechnologie(), r.getUrlDepot(),
            montant, r.getDevise(), r.getFormat(), r.getUrlFichier())));
    }

    @Override
    public void ajouterVersion(VersionRequest r, StreamObserver<LivrableReply> out) {
        repondre(out, service.ajouterVersion(r.getId(), r.getNumero(), r.getDescription()));
    }

    @Override
    public void terminer(IdRequest r, StreamObserver<LivrableReply> out) {
        repondre(out, service.terminer(r.getId()));
    }

    private void repondre(StreamObserver<LivrableReply> out, LivrableVue v) {
        out.onNext(versProto(v));
        out.onCompleted();
    }

    private LivrableReply versProto(LivrableVue v) {
        return LivrableReply.newBuilder()
            .setId(v.id()).setNom(v.nom()).setProjetId(v.projetId()).setTacheId(v.tacheId())
            .setType(v.type().name()).setEtat(v.etat().name()).setVersionnable(v.versionnable())
            .putAllDetails(v.details()).addAllVersions(v.versions())
            .build();
    }
}
