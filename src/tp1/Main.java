package tp1;

import java.util.*;
import java.util.function.Predicate;

public class Main {

    public static <T> void afficherListe(List<T> liste) {
        for (T elem : liste) {
            System.out.println(elem);
        }
    }

    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> res = new ArrayList<>();
        for (T elem : liste) {
            if (critere.test(elem)) {
                res.add(elem);
            }
        }
        return res;
    }

    public static void main(String[] args) {

        // ======= MÉDIAS =======
        Media l1 = new Livre("Le Petit Prince", 1943, "Saint-Exupéry", 96);
        Media l2 = new Livre("Java pour les Nuls", 2015, "Barry Burd", 400);
        Media l3 = new Livre("Harry Potter à l’école des sorciers", 1997, "J. K. Rowling", 320);
        Media l4 = new Livre("Les Misérables", 1862, "Victor Hugo", 1500);

        Media cd1 = new CD("M.I.L.S 3", 2020, "Ninho", 55);
        Media cd2 = new CD("Thriller", 1982, "Michael Jackson", 42);
        Media cd3 = new CD("JVLIVS II", 2021, "SCH", 70);
        Media cd4 = new CD("Trinity", 2020, "Laylow", 53);

        List<Media> stock = List.of(l1, l2, l3, l4, cd1, cd2, cd3, cd4);

        // ======= MEMBRES =======
        Membre m1 = new Membre("Garvan", 1);
        Membre m2 = new Membre("Chloé", 2);

        // ======= EMPRUNTS =======
        m1.emprunterMedia(l1);
        m2.emprunterMedia(cd1);

        // ======= AFFICHAGE DES MEMBRES =======
        System.out.println("=== LISTE DES MEMBRES ===");
        for (Membre m : Membre.getMembres()) {
            System.out.println(m);
        }

        // ======= TEST POLYMORPHISME =======
        System.out.println("\n=== DETAILS DES MEDIAS ===");
        for (Media m : stock) {
            m.afficherDetails();
            System.out.println("-----");
        }

        // ======= DISPONIBILITE =======
        System.out.println("\n=== DISPONIBILITE ===");
        for (Media media : stock) {
            boolean estEmprunte = false;
            for (Membre membre : Membre.getMembres()) {
                if (membre.getMediasEmpruntes().contains(media)) {
                    estEmprunte = true;
                    break;
                }
            }

            if (media instanceof Empruntable) {
                System.out.println(
                        media.getTitre() + " → " +
                                (estEmprunte ? "INDISPONIBLE" : "DISPONIBLE")
                );
            }
        }

        // ======= FILTRAGE =======
        System.out.println("\n=== Médias après 2000 ===");
        afficherListe(filtrer(stock, m -> m.getAnneePublication() > 2000));

        // ======= ÉTAPE 5 : TRI =======
        System.out.println("\n=== Tri des Médias par année décroissante puis titre ===");
        List<Media> mediasTrie = new ArrayList<>(stock); // copie pour ne pas modifier stock
        mediasTrie.sort(CollectionsUtils.mediaComparator());
        afficherListe(mediasTrie);

        System.out.println("\n=== Tri des Livres par auteur puis titre ===");
        List<Livre> livres = new ArrayList<>();
        for (Media m : stock) {
            if (m instanceof Livre) livres.add((Livre) m);
        }
        livres.sort(CollectionsUtils.livreComparator());
        afficherListe(livres);

        // ======= ÉTAPE 6.1 : COPIE DE COLLECTION =======
        System.out.println("\n=== Test copierCollection ===");
        List<Media> copieStock = new ArrayList<>();
        CollectionsUtils.copierCollection(stock, copieStock);
        System.out.println("Contenu de la copie :");
        afficherListe(copieStock);

        // ======= ÉTAPE 6.2 : Médias empruntés sans doublons =======
        System.out.println("\n=== Médias empruntés sans doublons ===");
        Set<Media> mediasEmpruntes = new HashSet<>();
        for (Membre membre : Membre.getMembres()) {
            mediasEmpruntes.addAll(membre.getMediasEmpruntes());
        }
        afficherListe(new ArrayList<>(mediasEmpruntes));

        // ======= ÉTAPE 6.3 : Filtrage polymorphe (seulement les Livres) =======
        System.out.println("\n=== Filtrage polymorphe : uniquement les Livres ===");
        List<Media> livresFiltrés = filtrer(stock, m -> m instanceof Livre);
        afficherListe(livresFiltrés);
    }
}
