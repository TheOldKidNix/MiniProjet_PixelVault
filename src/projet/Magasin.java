package projet;

import java.util.ArrayList;
import java.util.HashMap;

public class Magasin {

    private String nom;
    private ArrayList<Produit> produits;
    private ArrayList<Client> clients;
    private ArrayList<Employe> employes;
    private double chiffreAffaires;

    public Magasin(String nom) {
        this.nom = nom;
        this.produits = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.employes = new ArrayList<>();
        this.chiffreAffaires = 0;
    }

    public String getNom() {
        return nom;
    }

    public void ajouterProduit(Produit produit) {
        if (rechercherProduit(produit.getReference()) != null) {
            throw new DonneeInvalideException("La référence " + produit.getReference()
                    + " existe déjà.");
        }
        produits.add(produit);
    }

    public Produit rechercherProduit(String reference) {
        for (Produit produit : produits) {
            if (produit.getReference().equalsIgnoreCase(reference)) {
                return produit;
            }
        }
        return null;
    }

    public void modifierPrix(String reference, double prix) throws ElementIntrouvableException {
        Produit produit = rechercherProduit(reference);
        if (produit == null) {
            throw new ElementIntrouvableException("Aucun produit avec la référence "
                    + reference + ".");
        }
        produit.setPrix(prix);
    }

    public void supprimerProduit(String reference) throws ElementIntrouvableException {
        Produit produit = rechercherProduit(reference);
        if (produit == null) {
            throw new ElementIntrouvableException("Aucun produit avec la référence "
                    + reference + ".");
        }
        produits.remove(produit);
    }

    public void afficherProduits() {
        if (produits.isEmpty()) {
            System.out.println("Aucun produit enregistré.");
            return;
        }
        for (Produit produit : produits) {
            produit.afficherInformations();
        }
    }

    public void ajouterClient(Client client) {
        if (rechercherClient(client.getEmail()) != null) {
            throw new DonneeInvalideException("L'email " + client.getEmail()
                    + " existe déjà.");
        }
        clients.add(client);
    }

    public Client rechercherClient(String email) {
        for (Client client : clients) {
            if (client.getEmail().equalsIgnoreCase(email)) {
                return client;
            }
        }
        return null;
    }

    public void afficherClients() {
        if (clients.isEmpty()) {
            System.out.println("Aucun client enregistré.");
            return;
        }
        for (Client client : clients) {
            client.afficherInformations();
        }
    }

    public void ajouterEmploye(Employe employe) {
        employes.add(employe);
    }

    public void afficherEmployes() {
        if (employes.isEmpty()) {
            System.out.println("Aucun employé enregistré.");
            return;
        }
        for (Employe employe : employes) {
            employe.afficherInformations();
        }
    }

    public double vendre(String email, String reference, int quantite)
            throws ElementIntrouvableException {
        Client client = rechercherClient(email);
        if (client == null) {
            throw new ElementIntrouvableException("Aucun client avec l'email " + email + ".");
        }
        Produit produit = rechercherProduit(reference);
        if (produit == null) {
            throw new ElementIntrouvableException("Aucun produit avec la référence "
                    + reference + ".");
        }
        if (quantite <= 0) {
            throw new DonneeInvalideException("La quantité doit être strictement positive.");
        }
        if (quantite > produit.getStock()) {
            throw new DonneeInvalideException("Stock insuffisant pour " + produit.getTitre()
                    + " (disponible : " + produit.getStock() + ").");
        }
        double montant = produit.getPrix() * quantite;
        produit.setStock(produit.getStock() - quantite);
        client.ajouterPoints(quantite);
        chiffreAffaires = chiffreAffaires + montant;
        return montant;
    }

    public double getChiffreAffaires() {
        return chiffreAffaires;
    }

    public int stockTotal() {
        int total = 0;
        for (Produit produit : produits) {
            total = total + produit.getStock();
        }
        return total;
    }

    public HashMap<String, Integer> statistiquesParType() {
        HashMap<String, Integer> statistiques = new HashMap<>();
        for (Produit produit : produits) {
            String type = produit.getType();
            int ancienneValeur = 0;
            if (statistiques.containsKey(type)) {
                ancienneValeur = statistiques.get(type);
            }
            statistiques.put(type, ancienneValeur + 1);
        }
        return statistiques;
    }

    public Client clientLePlusFidele() {
        Client meilleur = null;
        for (Client client : clients) {
            if (meilleur == null || client.getPoints() > meilleur.getPoints()) {
                meilleur = client;
            }
        }
        return meilleur;
    }

    public void afficherStatistiques() {
        System.out.println("=== STATISTIQUES " + nom.toUpperCase() + " ===");
        System.out.println("Produits enregistrés : " + produits.size());
        System.out.println("Stock total : " + stockTotal());
        System.out.printf("Chiffre d'affaires : %.2f DT%n", chiffreAffaires);

        HashMap<String, Integer> statistiques = statistiquesParType();
        System.out.println("Répartition par type :");
        for (String type : statistiques.keySet()) {
            System.out.println("   " + type + " : " + statistiques.get(type));
        }

        Client fidele = clientLePlusFidele();
        if (fidele != null && fidele.getPoints() > 0) {
            System.out.println("Meilleur client : " + fidele.getPrenom() + " "
                    + fidele.getNom() + " (" + fidele.getPoints() + " point(s))");
        } else {
            System.out.println("Aucune vente enregistrée pour le moment.");
        }
        System.out.println("Employés : " + employes.size());
    }
}
