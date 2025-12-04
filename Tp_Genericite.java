import java.util.*;
import java.util.function.Predicate;

public class Tp_Genericite {
    public static <T> void afficherListe(List<T> liste) {
        for (T elem : liste) System.out.println(elem);
    }

    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T elem : liste) if (critere.test(elem)) resultat.add(elem);
        return resultat;
    }

    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        destination.addAll(source);
    }

    public static void main(String[] args) {
        List<Media> medias = new ArrayList<>();
        medias.add(new Livre("Harry Potter", 2001, "J.K. Rowling", 450));
        medias.add(new Livre("Le Petit Prince", 1943, "Saint-Exupéry", 120));
        medias.add(new CD("Thriller", 1982, "Michael Jackson", 42));
        medias.add(new CD("Random Access Memories", 2013, "Daft Punk", 75));

        Membre m1 = new Membre("Alice", 1);
        Membre m2 = new Membre("Bob", 2);

        m1.emprunterMedia(medias.get(0));
        m1.emprunterMedia(medias.get(2));
        m2.emprunterMedia(medias.get(1));

        Set<Membre> membres = new HashSet<>();
        membres.add(m1);
        membres.add(m2);

        Map<Membre, List<Media>> emprunts = new HashMap<>();
        emprunts.put(m1, m1.getMediasEmpruntes());
        emprunts.put(m2, m2.getMediasEmpruntes());

        List<Media> mediasApres2010 = filtrer(medias, m -> m.getAnneePublication() > 2010);

        medias.sort((m1_, m2_) -> {
            int cmp = Integer.compare(m2_.getAnneePublication(), m1_.getAnneePublication());
            if (cmp == 0) return m1_.getTitre().compareTo(m2_.getTitre());
            return cmp;
        });

        System.out.println("\n--- Médias triés ---");
        afficherListe(medias);

        System.out.println("\n--- Médias après 2010 ---");
        afficherListe(mediasApres2010);

        System.out.println("\n--- Membres ---");
        afficherListe(new ArrayList<>(membres));

        List<Media> copieMedias = new ArrayList<>();
        copierCollection(medias, copieMedias);
        System.out.println("\n--- Copie de la liste de médias ---");
        afficherListe(copieMedias);

        Set<Media> mediasSansDoublons = new HashSet<>();
        for (List<Media> empruntListe : emprunts.values()) {
            mediasSansDoublons.addAll(empruntListe);
        }
        System.out.println("\n--- Médias empruntés (sans doublons) ---");
        afficherListe(new ArrayList<>(mediasSansDoublons));

        List<Media> seulementLivres = filtrer(medias, m -> m instanceof Livre);
        System.out.println("\n--- Liste des Livres uniquement ---");
        afficherListe(seulementLivres);
    }
}
