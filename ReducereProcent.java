package lab4;

import lab3.Comanda;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** Regula 1: procent fix din total (5 + N % 5 = 9% pentru N = 4). */
public class ReducereProcent implements RegulaReducere {
    private final int procent;

    public ReducereProcent(int procent) {
        if (procent < 0 || procent > 100) throw new IllegalArgumentException("Procent invalid: " + procent);
        this.procent = procent;
    }

    @Override
    public BigDecimal reducere(Comanda comanda) {
        return comanda.subtotalLinii().multiply(BigDecimal.valueOf(procent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String descriere() {
        return "Procent fix " + procent + "%";
    }
}
