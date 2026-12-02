package lab4;

import lab3.*;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Map;

/** E6: o zi la stand, versiunea 2: Catalog + interfete + reguli de reducere interschimbabile. */
public class ZiLaStand {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Stand stand = new Stand("Crepe Corner FFI");

        ClatitaDulce nutella = new ClatitaDulce("Nutella-banana", 30.0, 20, Dimensiune.MARE, "ciocolata");
        ClatitaDulce dulceata = new ClatitaDulce("Dulceata de visine", 24.0, 20, Dimensiune.MICA, "");
        ClatitaDulce branza = new ClatitaDulce("Branza dulce cu stafide", 26.0, 15, Dimensiune.MEDIE, "miere");
        ClatitaSarata sunca = new ClatitaSarata("Sunca-cascaval", 28.0, 25, Dimensiune.MEDIE, false);
        ClatitaSarata spanac = new ClatitaSarata("Spanac-feta", 27.0, 15, Dimensiune.MARE, false);
        ClatitaSarata pui = new ClatitaSarata("Pui-ciuperci", 32.0, 15, Dimensiune.MEDIE, true);
        Bautura limonada = new Bautura("Limonada", 15.0, 30, 400, false);
        Bautura cafea = new Bautura("Cafea latte", 18.0, 3, 300, true);   // stoc mic, intentionat
        Gustare gogosi = new Gustare("Mini-gogosi", 40.0, 10, 150);
        MeniuCombo comboDulce = new MeniuCombo("Combo dulce", branza, cafea);
        for (Produs p : new Produs[]{nutella, dulceata, branza, sunca, spanac, pui, limonada, cafea, gogosi, comboDulce})
            stand.adaugaProdus(p);

        RegulaReducere procent = new ReducereProcent(Parametri.PROCENT_FIX); // clasa
        RegulaReducere prag = ReguliStand.pestePrag();                        // lambda
        RegulaReducere oferta = new OfertaClatite();                          // regula proprie
        Catalog catalog = stand.getCatalog();

        System.out.println("=== " + stand.getNume() + ": deschidere (N=" + Parametri.N + ") ===");
        System.out.println("Reguli: " + procent.descriere() + " | " + prag.descriere() + " | " + oferta.descriere());
        catalog.afiseaza();
        System.out.println("Valoare stoc la deschidere: " + catalog.valoareStoc() + " lei");

        System.out.println("\n>>> Comanda 1 (toate regulile)");
        Comanda c1 = new Comanda(); c1.adauga(nutella, 1); c1.adauga(limonada, 2);
        System.out.println(stand.emiteBon(c1, procent, prag, oferta));

        System.out.println(">>> Comanda 2 (toate regulile; 3 clatite)");
        Comanda c2 = new Comanda(); c2.adauga(nutella, 2); c2.adauga(dulceata, 1); c2.adauga(limonada, 1);
        System.out.println(stand.emiteBon(c2, procent, prag, oferta));

        System.out.println(">>> Comanda 3 (toate regulile; peste prag, fara clatite)");
        Comanda c3 = new Comanda(); c3.adauga(gogosi, 2); c3.adauga(cafea, 1);
        System.out.println(stand.emiteBon(c3, procent, prag, oferta));

        System.out.println(">>> Comanda 4 (combo; toate regulile)");
        Comanda c4 = new Comanda(); c4.adauga(comboDulce, 1); c4.adauga(sunca, 1);
        System.out.println(stand.emiteBon(c4, procent, prag, oferta));

        System.out.println(">>> Comanda 5 (numai procentul fix)");
        Comanda c5 = new Comanda(); c5.adauga(pui, 1); c5.adauga(limonada, 1);
        System.out.println(stand.emiteBon(c5, procent));

        System.out.println(">>> Comanda 6 (cafea epuizata, refuzata; fara reguli)");
        Comanda c6 = new Comanda(); c6.adauga(cafea, 2); c6.adauga(limonada, 1);
        System.out.println(stand.emiteBon(c6));

        System.out.println(">>> Comanda 7 (trei clatite, toate regulile)");
        Comanda c7 = new Comanda(); c7.adauga(spanac, 1); c7.adauga(sunca, 2);
        System.out.println(stand.emiteBon(c7, procent, prag, oferta));

        System.out.println("=== Inchiderea zilei ===");
        System.out.println("Numar de bonuri: " + stand.numarBonuri());
        System.out.println("Incasari totale: " + stand.incasariTotale() + " lei");
        System.out.println("Top " + Parametri.TOP + " produse dupa vanzari:");
        int loc = 1;
        for (Produs p : catalog.top(Parametri.TOP, ComparatoareProdus.DUPA_VANZARI))
            System.out.println("  " + (loc++) + ". " + p.getNume() + ": " + p.getVandute() + " buc.");
        System.out.println("Valoare stoc ramas: " + catalog.valoareStoc() + " lei");
        System.out.println("Reduceri acordate pe reguli:");
        for (Map.Entry<String, BigDecimal> e : stand.reduceriPeReguli().entrySet())
            System.out.println("  " + e.getKey() + ": " + e.getValue() + " lei");
        System.out.println("  TOTAL reduceri: " + stand.totalReduceri() + " lei");
    }
}
