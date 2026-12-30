package tn.projet.livrable.domain;

import jakarta.persistence.Entity;
import java.util.*;

@Entity
public class LivrableLogiciel extends Livrable {
    private String technologie;
    private String urlDepot;

    @Override protected void appliquer(Details d) {
        refuser("montant", d.montant());
        refuser("devise", d.devise());
        refuser("format", d.format());
        refuser("urlFichier", d.urlFichier());
        if (!vide(d.technologie())) technologie = d.technologie();
        if (!vide(d.urlDepot())) urlDepot = d.urlDepot();
    }

    @Override protected List<String> champsManquants() {
        List<String> m = new ArrayList<>();
        if (vide(technologie)) m.add("technologie");
        if (vide(urlDepot)) m.add("urlDepot");
        return m;
    }

    @Override protected Map<String, Object> valeurs() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("technologie", technologie);
        m.put("urlDepot", urlDepot);
        return m;
    }
}
