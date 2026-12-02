package lab4;

import lab3.Comanda;
import java.math.BigDecimal;

/**
 * Interfata functionala: o regula de reducere primeste comanda si intoarce SUMA reducerii
 * (nu totalul redus), ca regulile sa poata fi comparate direct: cea mai mare reducere castiga.
 */
@FunctionalInterface
public interface RegulaReducere {
    BigDecimal reducere(Comanda comanda);

    /** Numele regulii, afisat pe bon si in raport. */
    default String descriere() {
        return "regula de reducere";
    }

    /** Da un nume unei reguli scrise ca lambda. */
    static RegulaReducere numita(String descriere, RegulaReducere regula) {
        return new RegulaReducere() {
            @Override public BigDecimal reducere(Comanda comanda) { return regula.reducere(comanda); }
            @Override public String descriere() { return descriere; }
        };
    }
}
