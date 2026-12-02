package lab4;

import lab3.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** E1: Produs este abstract; ordinea naturala = pret final, apoi nume, apoi id. */
public class Lab4E1Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        // Produs p = new Produs("x", 1);   // eroare de compilare: Produs este abstract
        List<Produs> produse = new ArrayList<>();
        produse.add(new Bautura("Limonada", 15, 10, 300, false));
        produse.add(new ClatitaDulce("Nutella", 30, 5, Dimensiune.MARE, "ciocolata"));
        produse.add(new Gustare("Mini-gogosi", 40, 8, 150));
        produse.add(new ClatitaSarata("Sunca-cascaval", 28, 12, Dimensiune.MEDIE, false));
        Collections.sort(produse);
        System.out.println("Sortate natural (pret final crescator):");
        produse.forEach(System.out::println);
    }
}
