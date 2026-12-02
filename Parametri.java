package lab4;

import lab3.Stand;
import java.math.BigDecimal;

/** Valorile care depind de parametrul personal N (o singura sursa: Stand.N). */
public final class Parametri {
    private Parametri() {}

    public static final int N = Stand.N;                              // 4
    public static final int PROCENT_FIX = 5 + N % 5;                  // 9 (%)
    public static final BigDecimal PRAG = BigDecimal.valueOf(100 + 10 * (N % 4)); // 100 lei
    public static final int TOP = 3 + N % 3;                          // 4 produse
    public static final BigDecimal REDUCERE_PESTE_PRAG = BigDecimal.valueOf(20);  // lei
}
