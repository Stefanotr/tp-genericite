import java.util.*;

public class Main {
    public static void main(String[] args) {

        // on va tout tester ici étape par étape
        // on a les classes media, livre, cd, membre et les outils dans utilitaires

        // -- etape 1 et 2 : creation des medias -----------------------------------------------------------------
        System.out.println("Epe 1 et 2 : creation des medias :");

        Media livre1 = new Livre("1984", 1949, "george orwell", 328);
        Media livre2 = new Livre("les misérables", 1862, "victor hugo", 1488);
        Media cd1 = new CD("thriller", 1982, "michael jackson", 42);

        System.out.println(livre1);
        System.out.println(livre2);
        System.out.println(cd1);

        // -- etape 3 : les collections --------------------------------------------------------------------------
        System.out.println("\nEtape 3 : collections");

        // on crée une liste pour les medias disponibles
        List<Media> catalogue = new ArrayList<>();
        catalogue.add(livre1);
        catalogue.add(livre2);
        catalogue.add(cd1);

        // on cree un ensemble de membres
        Set<Membre> membres = new HashSet<>();
        Membre alice = new Membre("alice", 1);
        Membre bob = new Membre("bob", 2);
        membres.add(alice);
        membres.add(bob);

        // on cree une map qui lie les membres et leurs emprunts
        Map<Membre, List<Media>> emprunts = new HashMap<>();
        emprunts.put(alice, new ArrayList<>());
        emprunts.put(bob, new ArrayList<>());

        // alice emprunte un livre
        emprunts.get(alice).add(livre1);

        // on affiche tout
        System.out.println("catalogue :");
        Utilitaires.afficherListe(catalogue);

        System.out.println("\nmembres :");
        Utilitaires.afficherListe(new ArrayList<>(membres));

        System.out.println("\nemprunts d’alice :");
        Utilitaires.afficherListe(emprunts.get(alice));

        // -- etape 4 : méthodes generiques -------------------------------------------------------------
        System.out.println("\nEtape 4 : methodes generiques :");

        // on filtre les livres publies apr 1900
        List<Media> recents = Utilitaires.filtrer(catalogue, m -> m.getAnneePublication() > 1900);
        System.out.println("livres recents :");
        Utilitaires.afficherListe(recents);

        // --etape 5 : tri et comparateurs -----------------------------------------------------------
        System.out.println("\nEtape 5 : tri :");

        // on trie le catalogue par annee décroissante
        catalogue.sort(new MediaComparateur());
        System.out.println("catalogue trié (annee decroissante) :");
        Utilitaires.afficherListe(catalogue);

        // on trie les livres uniquement par auteur
        List<Livre> livresSeulement = new ArrayList<>();
        for (Media m : catalogue) {
            if (m instanceof Livre) livresSeulement.add((Livre) m);
        }
        livresSeulement.sort(new LivreComparateur());
        System.out.println("\nlivres triés par auteur :");
        Utilitaires.afficherListe(livresSeulement);

        // Etape 6.1 : copier une collection
        System.out.println("\n===== etape 6.1 : copier une collection =====");

        List<Media> copieCatalogue = new ArrayList<>();
        Utilitaires.copierCollection(catalogue, copieCatalogue);
        System.out.println("copie du catalogue :");
        Utilitaires.afficherListe(copieCatalogue);

        // Etape 6.2 : medias empruntés sans doublons
        System.out.println("\n===== etape 6.2 : medias empruntes sans doublons =====");

        // bob emprunte le meme cd qu’alice
        emprunts.get(bob).add(cd1);

        Set<Media> tousLesEmprunts = new HashSet<>();
        for (List<Media> liste : emprunts.values()) {
            tousLesEmprunts.addAll(liste);
        }
        System.out.println("liste des medias empruntes sans doublons :");
        Utilitaires.afficherListe(new ArrayList<>(tousLesEmprunts));

        // Etape 6.3 : filtrage polymorphe
        System.out.println("\n===== etape 6.3 : filtrage polymorphe =====");

        // on garde seulement les livres dans le catalogue
        List<Media> livresFiltres = Utilitaires.filtrer(catalogue, m -> m instanceof Livre);
        System.out.println("livres uniquement :");
        Utilitaires.afficherListe(livresFiltres);

        // fin du programme
        System.out.println("\nFin du test =)");
    }
}