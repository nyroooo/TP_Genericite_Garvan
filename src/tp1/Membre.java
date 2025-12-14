package tp1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Membre {

    private String nom;
    private int id;
    private List<Media> mediasEmpruntes = new ArrayList<>();

    // ===== STOCKAGE DES MEMBRES =====
    private static Set<Membre> membres = new HashSet<>();

    public Membre(String nom, int id) {
        this.nom = nom;
        this.id = id;
        membres.add(this);
    }

    public String getNom() {
        return nom;
    }

    public int getId() {
        return id;
    }

    public List<Media> getMediasEmpruntes() {
        return mediasEmpruntes;
    }

    public void emprunterMedia(Media media) {
        if (!mediasEmpruntes.contains(media)) {
            mediasEmpruntes.add(media);
        }
    }

    public static Set<Membre> getMembres() {
        return membres;
    }

    @Override
    public String toString() {
        return "Membre {" + nom + ", " + id + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Membre)) return false;
        Membre m = (Membre) o;
        return id == m.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
