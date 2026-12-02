package lab4;

import lab3.Comanda;
import lab3.LinieComanda;
import java.math.BigDecimal;

/**
 * Regula 3: regula proprie a standului din lucrarea 3, mutata din Comanda intr-o clasa separata.
 * La cel putin 3 clatite in comanda, cea mai ieftina clatita este gratuita.
 */
public class OfertaClatite implements RegulaReducere {
    public static final int PRAG_CLATITE = 3;

    @Override
    public BigDecimal reducere(Comanda comanda) {
        int nrClatite = 0;
        BigDecimal celMaiIeftina = null;
        for (LinieComanda l : comanda.getLinii()) {
            if (l.getProdus().esteClatita()) {            // polimorfism, fara instanceof pe clase
                nrClatite += l.getCantitate();
                BigDecimal pu = l.pretUnitar();
                if (celMaiIeftina == null || pu.compareTo(celMaiIeftina) < 0) celMaiIeftina = pu;
            }
        }
        return (nrClatite >= PRAG_CLATITE && celMaiIeftina != null)
                ? celMaiIeftina : BigDecimal.ZERO.setScale(2);
    }

    @Override
    public String descriere() {
        return "Oferta " + PRAG_CLATITE + "+: cea mai ieftina clatita gratuita";
    }
}
