package lab4;

import lab3.*;
import java.util.Locale;

/** E3: Catalog polimorf. O subclasa noua (Inghetata) apare fara nicio modificare in Catalog. */
public class Lab4E3Main {

    /** Subclasa noua, definita doar aici: Catalog nu o cunoaste. */
    static class Inghetata extends Produs {
        Inghetata(String nume, double pret, int stoc) { super(nume, pret, stoc); }
        @Override public String categorie() { return "Inghetata"; }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Catalog catalog = new Catalog();
        catalog.adauga(new ClatitaDulce("Nutella", 30, 10, Dimensiune.MARE, "ciocolata")); // 37.00
        catalog.adauga(new Bautura("Limonada", 15, 20, 400, false));                        // 17.50
        catalog.adauga(new Gustare("Mini-gogosi", 40, 8, 150));                              // 60.00
        System.out.println("=== Catalog ===");
        catalog.afiseaza();
        System.out.println("Valoare stoc: " + catalog.valoareStoc() + " lei");
        System.out.println("Manual: 37.00*10 + 17.50*20 + 60.00*8 = 370 + 350 + 480 = 1200.00");

        catalog.adauga(new Inghetata("Inghetata vanilie", 12, 10));
        System.out.println("\nDupa adaugarea unei categorii noi:");
        catalog.afiseaza();
        System.out.println("Valoare stoc: " + catalog.valoareStoc() + " lei (1200.00 + 120.00)");
        System.out.println("Clatite: " + catalog.dinCategoria("Clatita").size()
                + " | Bauturi: " + catalog.dinCategoria("Bautura").size()
                + " | Inghetata: " + catalog.dinCategoria("Inghetata").size());
    }
}
