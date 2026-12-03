package projet;

public abstract class Personne {

    private String email;
    private String nom;
    private String prenom;

    public Personne(String email, String nom, String prenom) {
        setEmail(email);
        setNom(nom);
        setPrenom(prenom);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new DonneeInvalideException("L'email est invalide.");
        }
        this.email = email.trim();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new DonneeInvalideException("Le nom ne peut pas être vide.");
        }
        this.nom = nom.trim();
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new DonneeInvalideException("Le prénom ne peut pas être vide.");
        }
        this.prenom = prenom.trim();
    }

    public abstract String getRole();

    public void afficherInformations() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return getRole() + " : " + prenom + " " + nom + " (" + email + ")";
    }
}
