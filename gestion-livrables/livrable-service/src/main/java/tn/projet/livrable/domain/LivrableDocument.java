package tn.projet.livrable.domain;

import jakarta.persistence.Entity;
import java.util.*;

@Entity
public class LivrableDocument extends Livrable {
    private String format;
    private String urlFichier;

    @Override protected void appliquer(Details d) {
        refuser("technologie", d.technologie());
        refuser("urlDepot", d.urlDepot());
        refuser("montant", d.montant());
        refuser("devise", d.devise());
        if (!vide(d.format())) format = d.format();
        if (!vide(d.urlFichier())) urlFichier = d.urlFichier();
    }

    @Override protected List<String> champsManquants() {
        List<String> m = new ArrayList<>();
        if (vide(format)) m.add("format");
        if (vide(urlFichier)) m.add("urlFichier");
        return m;
    }

    @Override protected Map<String, Object> valeurs() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("format", format);
        m.put("urlFichier", urlFichier);
        return m;
    }
}
