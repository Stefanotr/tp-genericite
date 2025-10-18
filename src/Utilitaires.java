import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.Collection;

public class Utilitaires {

    // afficher tous les elements de liste
    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            System.out.println(element.toString());
        }
    }

    // filtrer une liste selon un critere
    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T element : liste) {
            if (critere.test(element)) { // si l'élément respecte la condition
                resultat.add(element);
            }
        }
        return resultat;
    }
    // etape6 methode generique pour copier une collection
    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        for (T element : source) {
            destination.add(element);
        }
    }
}