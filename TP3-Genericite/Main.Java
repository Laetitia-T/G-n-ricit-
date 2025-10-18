import java.util.*;

public class Main {
    public static void main(String[] args) {

        // exemple de medias
        Livre l1 = new Livre("1984", 1949, "George Orwell", 350);
        Livre l2 = new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupéry", 100);
        Livre l3 = new Livre("Clean Code", 2008, "Robert C. Martin", 464);
        CD cd1 = new CD("Thriller", 1982, "Michael Jackson", 42);
        CD cd2 = new CD("Random Access Memories", 2013, "Daft Punk", 74);

        List<Media> bibliotheque = new ArrayList<>();
        bibliotheque.addAll(Arrays.asList(l1, l2, l3, cd1, cd2));

        // exemple de membres
        Membre m1 = new Membre("Tata", 1);
        Membre m2 = new Membre("Toto", 2);

        Set<Membre> membres = new HashSet<>();
        membres.add(m1);
        membres.add(m2);

        // Emprunts
        m1.emprunterMedia(l3);
        m1.emprunterMedia(cd2);
        m2.emprunterMedia(l2);
        m2.emprunterMedia(cd1);

        Map<Membre, List<Media>> emprunts = new HashMap<>();
        emprunts.put(m1, m1.getMediasEmpruntes());
        emprunts.put(m2, m2.getMediasEmpruntes());

        // Affichage
        System.out.println("Liste des médias :");
        Utils.afficherListe(bibliotheque);

        System.out.println("\nFiltrage médias après 2010 :");
        Utils.afficherListe(Utils.filtrer(bibliotheque, m -> m.getAnneePublication() > 2010));

        System.out.println("\nFiltrage membres nom commence par T :");
        Utils.afficherListe(Utils.filtrer(new ArrayList<>(membres), m -> m.getNom().startsWith("T")));

        System.out.println("\nTri médias (année, titre) :");
        bibliotheque.sort(Comparateurs.mediaParAnneeDescPuisTitre());
        Utils.afficherListe(bibliotheque);
    }
}
