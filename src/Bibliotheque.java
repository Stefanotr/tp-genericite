import java.util.*;

public class Bibliotheque {

    // Liste des media (livres, CD…)
    private List<Media> catalogue;

    // Ensemble des membres
    private Set<Membre> membres;

    // Association Membre et Liste de medias emprunte
    private Map<Membre, List<Media>> emprunts;

    // Constructeur
    public Bibliotheque() {
        catalogue = new ArrayList<>();
        membres = new HashSet<>();
        emprunts = new HashMap<>();
    }

    // Methodes
    public void ajouterMedia(Media media) {
        catalogue.add(media);
    }

    public void ajouterMembre(Membre membre) {
        membres.add(membre);
    }

    // Associer un membre et un media emprunte
    public void emprunter(Membre membre, Media media) {
        // si le membre n’a encore rien emprunté, on crée une liste pour lui
        emprunts.computeIfAbsent(membre, m -> new ArrayList<>()).add(media);
    }

    // Affichage collections
    public void afficherCatalogue() {
        System.out.println("Catalogue des médias :");
        for (Media m : catalogue) {
            System.out.println(" - " + m + " → " + m.getDescription());
        }
    }

    public void afficherMembres() {
        System.out.println("\nListe des membres :");
        for (Membre m : membres) {
            System.out.println(" - " + m);
        }
    }

    public void afficherEmprunts() {
        System.out.println("\nEmprunts :");
        for (Map.Entry<Membre, List<Media>> e : emprunts.entrySet()) {
            System.out.println(e.getKey().getNom() + " a emprunté :");
            for (Media med : e.getValue()) {
                System.out.println("   • " + med.getTitre());
            }
        }
    }
}