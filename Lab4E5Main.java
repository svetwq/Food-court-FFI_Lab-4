package lab4;

import lab3.*;
import java.util.Locale;

/** E5: aceeasi comanda emisa cu trei reguli diferite -> trei totaluri diferite. */
public class Lab4E5Main {

    private static Comanda comanda(Produs nutella, Produs dulceata, Produs limonada) {
        Comanda c = new Comanda();
        c.adauga(nutella, 2);   // 2 x 37.00 = 74.00
        c.adauga(dulceata, 1);  // 21.00
        c.adauga(limonada, 1);  // 17.50   -> subtotal 112.50
        return c;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Stand stand = new Stand("Crepe Corner FFI");
        Produs nutella = new ClatitaDulce("Nutella-banana", 30, 10, Dimensiune.MARE, "ciocolata");
        Produs dulceata = new ClatitaDulce("Dulceata de visine", 24, 10, Dimensiune.MICA, "");
        Produs limonada = new Bautura("Limonada", 15, 10, 400, false);

        RegulaReducere procent = new ReducereProcent(Parametri.PROCENT_FIX);   // clasa
        RegulaReducere prag = ReguliStand.pestePrag();                          // lambda
        RegulaReducere oferta = new OfertaClatite();                            // regula proprie

        Bon b1 = stand.emiteBon(comanda(nutella, dulceata, limonada), procent);
        Bon b2 = stand.emiteBon(comanda(nutella, dulceata, limonada), prag);
        Bon b3 = stand.emiteBon(comanda(nutella, dulceata, limonada), oferta);
        System.out.println(b1); System.out.println(b2); System.out.println(b3);
        System.out.println("Manual (subtotal 112.50):");
        System.out.println("  procent 9%   : 112.50 * 0.09 = 10.125 -> 10.13 -> total 102.37");
        System.out.println("  peste prag   : 112.50 > 100 -> -20.00        -> total 92.50");
        System.out.println("  3+ clatite   : cea mai ieftina (21.00)       -> total 91.50");

        Bon b4 = stand.emiteBon(comanda(nutella, dulceata, limonada), procent, prag, oferta);
        System.out.println("Cu toate regulile se alege cea mai avantajoasa:");
        System.out.println(b4);
    }
}
