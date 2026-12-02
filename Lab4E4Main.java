package lab4;

import lab3.*;
import java.util.Locale;

/** E4: trei ordini ale catalogului si top(k) dupa vanzari, comparat cu bonurile zilei. */
public class Lab4E4Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Stand stand = new Stand("Crepe Corner FFI");
        Produs nutella = new ClatitaDulce("Nutella", 30, 20, Dimensiune.MARE, "ciocolata");
        Produs sunca = new ClatitaSarata("Sunca-cascaval", 28, 20, Dimensiune.MEDIE, false);
        Produs limonada = new Bautura("Limonada", 15, 20, 400, false);
        Produs gogosi = new Gustare("Mini-gogosi", 40, 20, 150);
        Produs cafea = new Bautura("Cafea", 12, 20, 300, false);
        for (Produs p : new Produs[]{nutella, sunca, limonada, gogosi, cafea}) stand.adaugaProdus(p);

        Comanda c1 = new Comanda(); c1.adauga(limonada, 3); c1.adauga(nutella, 1);
        Comanda c2 = new Comanda(); c2.adauga(limonada, 1); c2.adauga(gogosi, 2);
        Comanda c3 = new Comanda(); c3.adauga(sunca, 2); c3.adauga(nutella, 1);
        for (Comanda c : new Comanda[]{c1, c2, c3}) System.out.println(stand.emiteBon(c));

        Catalog catalog = stand.getCatalog();
        System.out.println("--- Ordinea naturala (Comparable: pret final) ---");
        catalog.afiseaza(java.util.Comparator.naturalOrder());
        System.out.println("--- Dupa nume ---");
        catalog.afiseaza(ComparatoareProdus.DUPA_NUME);
        System.out.println("--- Dupa vanzari ---");
        catalog.afiseaza(ComparatoareProdus.DUPA_VANZARI);

        System.out.println("--- Top " + Parametri.TOP + " dupa vanzari ---");
        for (Produs p : catalog.top(Parametri.TOP, ComparatoareProdus.DUPA_VANZARI))
            System.out.println("  " + p.getNume() + ": " + p.getVandute() + " buc.");
        System.out.println("Din bonuri: limonada 3+1=4, nutella 1+1=2, sunca 2, gogosi 2, cafea 0");
    }
}
