package projet;

public class Employe extends Personne {

    private String poste;

    public Employe(String email, String nom, String prenom, String poste) {
        super(email, nom, prenom);
        setPoste(poste);
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        if (poste == null || poste.trim().isEmpty()) {
            throw new DonneeInvalideException("Le poste ne peut pas être vide.");
        }
        this.poste = poste.trim();
    }

    @Override
    public String getRole() {
        return "Employé";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + poste;
    }
}
