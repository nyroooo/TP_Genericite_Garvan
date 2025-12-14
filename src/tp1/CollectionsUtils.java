package tp1;

import java.util.*;
import java.util.function.Predicate;

public class CollectionsUtils {

    public static <T> void afficherListe(List<T> liste) {
        for (T e : liste) {
            System.out.println(e);
        }
    }

    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T e : liste) {
            if (critere.test(e)) {
                resultat.add(e);
            }
        }
        return resultat;
    }

    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        destination.addAll(source);
    }

    public static Comparator<Media> mediaComparator() {
        return (m1, m2) -> {
            int byYear = Integer.compare(m2.getAnneePublication(), m1.getAnneePublication());
            if (byYear != 0) return byYear;
            return m1.getTitre().compareToIgnoreCase(m2.getTitre());
        };
    }

    public static Comparator<Livre> livreComparator() {
        return Comparator.comparing(Livre::getDescription)
                .thenComparing(Livre::getTitre);
    }
}
