package lab4;

import lab3.Produs;
import java.util.Comparator;

/** Ordini suplimentare (din afara clasei). Ordinea naturala ramane Produs.compareTo. */
public final class ComparatoareProdus {
    private ComparatoareProdus() {}

    public static final Comparator<Produs> DUPA_NUME =
            Comparator.comparing(Produs::getNume, String.CASE_INSENSITIVE_ORDER);

    /** Pret final crescator; la egalitate dupa nume. */
    public static final Comparator<Produs> DUPA_PRET =
            Comparator.comparingDouble(Produs::pretFinal).thenComparing(DUPA_NUME);

    /** Unitati vandute descrescator (cel mai vandut primul); la egalitate dupa nume. */
    public static final Comparator<Produs> DUPA_VANZARI =
            Comparator.comparingInt(Produs::getVandute).reversed().thenComparing(DUPA_NUME);
}
