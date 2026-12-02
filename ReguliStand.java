package lab4;

import java.math.BigDecimal;

/** Regula 2, scrisa ca expresie LAMBDA: reducere fixa pentru comenzile care DEPASESC pragul. */
public final class ReguliStand {
    private ReguliStand() {}

    public static RegulaReducere pestePrag() {
        return RegulaReducere.numita(
                "Peste prag " + Parametri.PRAG + " lei: -" + Parametri.REDUCERE_PESTE_PRAG + " lei",
                comanda -> comanda.subtotalLinii().compareTo(Parametri.PRAG) > 0
                        ? Parametri.REDUCERE_PESTE_PRAG.setScale(2) : BigDecimal.ZERO.setScale(2));
    }
}
