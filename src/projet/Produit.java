package projet;

public abstract class Produit implements Vendable {

    private String reference;
    private String titre;
    private double prix;
    private int stock;

    public Produit(String reference, String titre, double prix, int stock) {
        setReference(reference);
        setTitre(titre);
        setPrix(prix);
        setStock(stock);
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        if (reference == null || reference.trim().isEmpty()) {
            throw new DonneeInvalideException("La référence ne peut pas être vide.");
        }
        this.reference = reference.trim();
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        if (titre == null || titre.trim().isEmpty()) {
            throw new DonneeInvalideException("Le titre ne peut pas être vide.");
        }
        this.titre = titre.trim();
    }

    @Override
    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix <= 0) {
            throw new DonneeInvalideException("Le prix doit être strictement positif.");
        }
        this.prix = prix;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new DonneeInvalideException("Le stock ne peut pas être négatif.");
        }
        this.stock = stock;
    }

    public abstract String getType();

    public void afficherInformations() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "[" + reference + "] " + getType() + " - " + titre + " - "
                + String.format("%.2f", prix) + " DT - stock : " + stock;
    }
}
