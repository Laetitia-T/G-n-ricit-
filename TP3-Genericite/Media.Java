public abstract class Media {

    //champs privé
    private String titre;
    private int anneePublication;

//constructeur par defaut
    abstract Media() {
        this.titre = "";
        this.anneePublication = 0;
    }

    //constructeur (avec paramètres)
    abstract Media(String titre, int anneePublication) {
        this.titre = titre;
        this.anneePublication = anneePublication;
    }

    //getter
    public String getTitre() {
        return titre;
    }
    //getter
    public int getAnneePublication() {
        return anneePublication;
    }
    public abstract String getDescription();


    @Override
    public String toString() {
        return titre + " (" + anneePublication + ")";
    }
}