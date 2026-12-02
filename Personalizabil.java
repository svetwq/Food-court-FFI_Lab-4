package lab4;

import java.util.List;

/**
 * Capacitate: produsul poate primi ingrediente/optiuni suplimentare.
 * Interfata (nu clasa abstracta): "poate face", implementata de clase din ramuri diferite
 * (ClatitaDulce din ramura clatitelor, Bautura direct sub Produs) si nu are stare comuna.
 */
public interface Personalizabil {
    List<String> optiuni();

    default String descrierePersonalizare() {
        List<String> o = optiuni();
        return o.isEmpty() ? "fara personalizari" : "personalizat: " + String.join(", ", o);
    }
}
