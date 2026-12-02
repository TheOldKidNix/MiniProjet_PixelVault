package projet;

public class Console extends Produit {

    private String marque;
    private int stockage;

    public Console(String reference, String titre, double prix, int stock, String marque, int stockage) {
        super(reference, titre, prix, stock);
        setMarque(marque);
        setStockage(stockage);
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        if (marque == null || marque.trim().isEmpty()) {
            throw new DonneeInvalideException("La marque ne peut pas être vide.");
        }
        this.marque = marque.trim();
    }

    public int getStockage() {
        return stockage;
    }

    public void setStockage(int stockage) {
        if (stockage <= 0) {
            throw new DonneeInvalideException("Le stockage doit être strictement positif.");
        }
        this.stockage = stockage;
    }

    @Override
    public String getType() {
        return "Console";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + marque + " - " + stockage + " Go";
    }
}
