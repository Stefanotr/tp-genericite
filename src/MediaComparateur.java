import java.util.Comparator;

public class MediaComparateur implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        // tri par annee >>
        int diff = Integer.compare(m2.getAnneePublication(), m1.getAnneePublication());
        if (diff != 0) return diff;

        // tri par titre
        return m1.getTitre().compareTo(m2.getTitre());
    }
}
