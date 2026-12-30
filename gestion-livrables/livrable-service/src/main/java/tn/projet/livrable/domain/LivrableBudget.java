package tn.projet.livrable.domain;

import jakarta.persistence.Entity;
import java.math.BigDecimal;
import java.util.*;

@Entity
public class LivrableBudget extends Livrable {
    private BigDecimal montant;
    private String devise;

    @Override protected void appliquer(Details d) {
        refuser("technologie", d.technologie());
        refuser("urlDepot", d.urlDepot());
        refuser("format", d.format());
        refuser("urlFichier", d.urlFichier());
        if (d.montant() != null) {
            if (d.montant().signum() <= 0) throw new IllegalArgumentException("le montant doit être positif");
            montant = d.montant();
        }
        if (!vide(d.devise())) devise = d.devise();
    }

    @Override protected List<String> champsManquants() {
        List<String> m = new ArrayList<>();
        if (montant == null) m.add("montant");
        if (vide(devise)) m.add("devise");
        return m;
    }

    @Override protected Map<String, Object> valeurs() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("montant", montant == null ? null : montant.stripTrailingZeros().toPlainString());
        m.put("devise", devise);
        return m;
    }
}
