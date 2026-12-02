package lab4;

import lab3.Produs;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Catalogul standului. Lucreaza numai cu Produs: nu cunoaste nicio subclasa concreta. */
public class Catalog {
    private final List<Produs> produse = new ArrayList<>();

    public void adauga(Produs produs) {
        if (produs == null) throw new IllegalArgumentException("Produsul nu poate fi null.");
        if (!produse.contains(produs)) produse.add(produs);
    }

    public List<Produs> getProduse() {
        return Collections.unmodifiableList(produse);
    }

    /** Toate produsele, in ordinea adaugarii: categorie, pret de baza, pret final. */
    public void afiseaza() {
        afiseaza(null);
    }

    /** Aceleasi date, in ordinea data de comparator (null = ordinea adaugarii). */
    public void afiseaza(Comparator<Produs> ordine) {
        if (produse.isEmpty()) { System.out.println("Catalogul este gol."); return; }
        List<Produs> lista = new ArrayList<>(produse);
        if (ordine != null) lista.sort(ordine);
        for (Produs p : lista) {
            System.out.println(String.format(Locale.US,
                    "  %-14s %-26s baza %7.2f lei | final %7.2f lei | stoc %3d | vandute %3d",
                    p.categorie(), p.getNume(), p.getPretBaza(), p.pretFinal(), p.getStoc(), p.getVandute()));
        }
    }

    /** Suma preturilor finale inmultite cu stocul (BigDecimal). Combo-ul nu se numara dublu. */
    public BigDecimal valoareStoc() {
        BigDecimal total = BigDecimal.ZERO;
        for (Produs p : produse) total = total.add(p.valoareStoc());
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /** Produsele unei categorii; "Clatita" le cuprinde si pe "Clatita dulce" / "Clatita sarata". */
    public List<Produs> dinCategoria(String categorie) {
        if (categorie == null) throw new IllegalArgumentException("Categoria nu poate fi null.");
        String c = categorie.trim().toLowerCase(Locale.ROOT);
        List<Produs> rezultat = new ArrayList<>();
        for (Produs p : produse) {
            String pc = p.categorie().toLowerCase(Locale.ROOT);
            if (pc.equals(c) || pc.startsWith(c + " ")) rezultat.add(p);
        }
        return rezultat;
    }

    /** Primele k produse dupa criteriul dat. */
    public List<Produs> top(int k, Comparator<Produs> criteriu) {
        if (k < 0) throw new IllegalArgumentException("k nu poate fi negativ.");
        if (criteriu == null) throw new IllegalArgumentException("Criteriul este obligatoriu.");
        List<Produs> copie = new ArrayList<>(produse);
        copie.sort(criteriu);
        return new ArrayList<>(copie.subList(0, Math.min(k, copie.size())));
    }
}
