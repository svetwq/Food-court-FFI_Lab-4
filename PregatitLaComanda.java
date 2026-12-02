package lab4;

/**
 * Capacitate: produsul se pregateste la comanda si are un timp de asteptare.
 * Interfata, nu clasa abstracta: o gustare sau un combo nu au aceasta capacitate, iar
 * clasele care o au (clatite, bauturi) nu impart cod si stare.
 */
public interface PregatitLaComanda {
    int timpPregatireMin();

    default String estimare() {
        return "gata in ~" + timpPregatireMin() + " min";
    }
}
