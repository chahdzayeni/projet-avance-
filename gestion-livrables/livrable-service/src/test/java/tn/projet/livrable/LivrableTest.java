package tn.projet.livrable;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import tn.projet.livrable.domain.*;

/** Règles métier testées sans base ni Kafka. */
class LivrableTest {
    private Livrable nouveau(NatureTache n, boolean versionnable) {
        return Livrable.creer("L", 1L, 1L, n, versionnable);
    }

    @Test void laNatureDeLaTacheChoisitLeType() {
        assertInstanceOf(LivrableLogiciel.class, nouveau(NatureTache.DEVELOPPEMENT, false));
        assertInstanceOf(LivrableBudget.class, nouveau(NatureTache.BUDGETISATION, false));
        assertInstanceOf(LivrableDocument.class, nouveau(NatureTache.REDACTION, false));
    }

    @Test void unBudgetIncompletNeSeTerminePas() {
        Livrable l = nouveau(NatureTache.BUDGETISATION, false);
        assertThrows(RegleMetierException.class, l::terminer);
        l.completer(new Details(null, null, new BigDecimal("500"), "TND", null, null));
        l.terminer();
        assertEquals(Etat.TERMINE, l.getEtat());
        assertThrows(RegleMetierException.class, l::terminer);
    }

    @Test void unBudgetRefuseLesChampsDUnLogiciel() {
        Livrable l = nouveau(NatureTache.BUDGETISATION, false);
        assertThrows(IllegalArgumentException.class,
            () -> l.completer(new Details("Java", null, null, null, null, null)));
    }

    @Test void reglesDesVersions() {
        Livrable sans = nouveau(NatureTache.REDACTION, false);
        assertThrows(RegleMetierException.class, () -> sans.ajouterVersion("1.0", null));
        Livrable avec = nouveau(NatureTache.REDACTION, true);
        avec.completer(new Details(null, null, null, null, "PDF", "http://x/a.pdf"));
        assertThrows(RegleMetierException.class, avec::terminer);
        avec.ajouterVersion("1.0", "première");
        assertThrows(RegleMetierException.class, () -> avec.ajouterVersion("1.0", "doublon"));
        avec.terminer();
    }
}
