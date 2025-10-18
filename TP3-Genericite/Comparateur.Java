import java.util.Comparator;

public class Comparateur {
    public static Comparator<Media> mediaParAnneeDescPuisTitre() {
        return Comparator
                .comparing(Media::getAnneePublication).reversed()
                .thenComparing(Media::getTitre);
    }

    public static Comparator<Livre> livreParAuteurPuisTitre() {
        return Comparator
                .comparing(l -> ((Livre) l).getDescription())
                .thenComparing(Media::getTitre);
    }
}
