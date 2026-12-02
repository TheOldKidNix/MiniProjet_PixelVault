package projet;

public class Client extends Personne {

    private int points;

    public Client(String email, String nom, String prenom) {
        super(email, nom, prenom);
        this.points = 0;
    }

    public int getPoints() {
        return points;
    }

    public void ajouterPoints(int points) {
        if (points <= 0) {
            throw new DonneeInvalideException("Le nombre de points doit être strictement positif.");
        }
        this.points = this.points + points;
    }

    @Override
    public String getRole() {
        return "Client";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + points + " point(s)";
    }
}
