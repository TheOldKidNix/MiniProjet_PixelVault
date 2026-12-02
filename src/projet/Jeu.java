package projet;

public class Jeu extends Produit {

    private String plateforme;
    private String genre;

    public Jeu(String reference, String titre, double prix, int stock, String plateforme) {
        this(reference, titre, prix, stock, plateforme, "Non précisé");
    }

    public Jeu(String reference, String titre, double prix, int stock, String plateforme, String genre) {
        super(reference, titre, prix, stock);
        setPlateforme(plateforme);
        setGenre(genre);
    }

    public String getPlateforme() {
        return plateforme;
    }

    public void setPlateforme(String plateforme) {
        if (plateforme == null || plateforme.trim().isEmpty()) {
            throw new DonneeInvalideException("La plateforme ne peut pas être vide.");
        }
        this.plateforme = plateforme.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new DonneeInvalideException("Le genre ne peut pas être vide.");
        }
        this.genre = genre.trim();
    }

    @Override
    public String getType() {
        return "Jeu";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + plateforme + " - " + genre;
    }
}
