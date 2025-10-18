import java.util.Comparator;

public class LivreComparateur implements Comparator<Livre> {
    @Override
    public int compare(Livre l1, Livre l2) {
        // tri par auteur
        int diff = l1.getAuteur().compareTo(l2.getAuteur());
        if (diff != 0) return diff;

        // tri par titre
        return l1.getTitre().compareTo(l2.getTitre());
    }
}