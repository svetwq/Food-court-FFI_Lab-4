package lab4;

import lab3.*;
import java.util.List;
import java.util.Locale;

/** E2: capacitatile fiecarui produs; instanceof se foloseste NUMAI pentru interfete. */
public class Lab4E2Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Produs branza = new ClatitaDulce("Branza dulce", 26, 5, Dimensiune.MEDIE, "miere");
        Produs cafea = new Bautura("Cafea latte", 18, 5, 300, true);
        List<Produs> produse = List.of(
                new ClatitaDulce("Nutella", 30, 5, Dimensiune.MARE, "ciocolata"),
                new ClatitaSarata("Sunca-cascaval", 28, 5, Dimensiune.MEDIE, false),
                new Bautura("Limonada", 15, 5, 400, false),
                cafea,
                new Gustare("Mini-gogosi", 40, 5, 150),
                new MeniuCombo("Combo dulce", branza, cafea));
        for (Produs p : produse) {
            StringBuilder sb = new StringBuilder(p.getNume()).append(" -> ");
            boolean areCapacitati = false;
            if (p instanceof Personalizabil pers) { sb.append(pers.descrierePersonalizare()).append("; "); areCapacitati = true; }
            if (p instanceof PregatitLaComanda pl) { sb.append(pl.estimare()); areCapacitati = true; }
            if (!areCapacitati) sb.append("fara capacitati speciale");
            System.out.println(sb);
        }
    }
}
