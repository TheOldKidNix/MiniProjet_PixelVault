package projet;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Magasin magasin = new Magasin("PixelVault");
        initialiserDonnees(magasin);

        try {
            menuPrincipal(magasin, sc);
        } finally {
            sc.close();
        }
    }

    static void initialiserDonnees(Magasin magasin) {
        magasin.ajouterProduit(new Jeu("J001", "Elden Ring", 249, 10, "PC", "RPG"));
        magasin.ajouterProduit(new Jeu("J002", "Zelda: Tears of the Kingdom", 299, 6, "Switch", "Aventure"));
        magasin.ajouterProduit(new Jeu("J003", "EA Sports FC 26", 219, 20, "PS5"));
        magasin.ajouterProduit(new Console("C001", "PlayStation 5", 2199, 4, "Sony", 825));
        magasin.ajouterProduit(new Console("C002", "Nintendo Switch OLED", 1499, 8, "Nintendo", 64));

        magasin.ajouterClient(new Client("ahmed@mail.com", "Ben Ali", "Ahmed"));
        magasin.ajouterClient(new Client("sonia@mail.com", "Trabelsi", "Sonia"));
        magasin.ajouterClient(new Client("karim@mail.com", "Gharbi", "Karim"));

        magasin.ajouterEmploye(new Employe("leila@pixelvault.tn", "Mansouri", "Leila", "Responsable"));
        magasin.ajouterEmploye(new Employe("mehdi@pixelvault.tn", "Khelifi", "Mehdi", "Vendeur"));
    }

    static void menuPrincipal(Magasin magasin, Scanner sc) {
        int choix = -1;
        while (choix != 0) {
            afficherMenuPrincipal(magasin);
            choix = lireEntier(sc, "Votre choix : ");
            switch (choix) {
                case 1:
                    menuProduits(magasin, sc);
                    break;
                case 2:
                    menuClients(magasin, sc);
                    break;
                case 3:
                    vendreProduit(magasin, sc);
                    break;
                case 4:
                    magasin.afficherStatistiques();
                    break;
                case 5:
                    magasin.afficherEmployes();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Choix invalide (0 à 5).");
            }
        }
        System.out.println("Merci de votre visite !");
    }

    static void afficherMenuPrincipal(Magasin magasin) {
        System.out.println();
        System.out.println("==============================");
        System.out.println("        " + magasin.getNom().toUpperCase());
        System.out.println("==============================");
        System.out.println("1. Gérer les produits");
        System.out.println("2. Gérer les clients");
        System.out.println("3. Vendre un produit");
        System.out.println("4. Afficher les statistiques");
        System.out.println("5. Afficher le personnel");
        System.out.println("0. Quitter");
    }

    static void menuProduits(Magasin magasin, Scanner sc) {
        int choix = -1;
        while (choix != 0) {
            afficherMenuProduits();
            choix = lireEntier(sc, "Votre choix : ");
            switch (choix) {
                case 1:
                    ajouterJeu(magasin, sc);
                    break;
                case 2:
                    ajouterConsole(magasin, sc);
                    break;
                case 3:
                    magasin.afficherProduits();
                    break;
                case 4:
                    rechercherProduit(magasin, sc);
                    break;
                case 5:
                    modifierPrix(magasin, sc);
                    break;
                case 6:
                    supprimerProduit(magasin, sc);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Choix invalide (0 à 6).");
            }
        }
    }

    static void afficherMenuProduits() {
        System.out.println();
        System.out.println("=== GESTION DES PRODUITS ===");
        System.out.println("1. Ajouter un jeu");
        System.out.println("2. Ajouter une console");
        System.out.println("3. Afficher les produits");
        System.out.println("4. Rechercher un produit");
        System.out.println("5. Modifier le prix");
        System.out.println("6. Supprimer un produit");
        System.out.println("0. Retour");
    }

    static void menuClients(Magasin magasin, Scanner sc) {
        int choix = -1;
        while (choix != 0) {
            afficherMenuClients();
            choix = lireEntier(sc, "Votre choix : ");
            switch (choix) {
                case 1:
                    ajouterClient(magasin, sc);
                    break;
                case 2:
                    magasin.afficherClients();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Choix invalide (0 à 2).");
            }
        }
    }

    static void afficherMenuClients() {
        System.out.println();
        System.out.println("=== GESTION DES CLIENTS ===");
        System.out.println("1. Ajouter un client");
        System.out.println("2. Afficher les clients");
        System.out.println("0. Retour");
    }

    static void ajouterJeu(Magasin magasin, Scanner sc) {
        System.out.println("=== NOUVEAU JEU ===");
        String reference = lireTexte(sc, "Référence : ");
        String titre = lireTexte(sc, "Titre : ");
        double prix = lireDouble(sc, "Prix (DT) : ");
        int stock = lireEntier(sc, "Stock : ");
        String plateforme = lireTexte(sc, "Plateforme : ");
        String genre = lireTexte(sc, "Genre : ");

        try {
            magasin.ajouterProduit(new Jeu(reference, titre, prix, stock, plateforme, genre));
            System.out.println("Jeu ajouté avec succès.");
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    static void ajouterConsole(Magasin magasin, Scanner sc) {
        System.out.println("=== NOUVELLE CONSOLE ===");
        String reference = lireTexte(sc, "Référence : ");
        String titre = lireTexte(sc, "Titre : ");
        double prix = lireDouble(sc, "Prix (DT) : ");
        int stock = lireEntier(sc, "Stock : ");
        String marque = lireTexte(sc, "Marque : ");
        int stockage = lireEntier(sc, "Stockage (Go) : ");

        try {
            magasin.ajouterProduit(new Console(reference, titre, prix, stock, marque, stockage));
            System.out.println("Console ajoutée avec succès.");
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    static void rechercherProduit(Magasin magasin, Scanner sc) {
        String reference = lireTexte(sc, "Référence : ");
        Produit produit = magasin.rechercherProduit(reference);
        if (produit == null) {
            System.out.println("Aucun produit trouvé.");
        } else {
            System.out.println(produit);
        }
    }

    static void modifierPrix(Magasin magasin, Scanner sc) {
        String reference = lireTexte(sc, "Référence : ");
        double prix = lireDouble(sc, "Nouveau prix (DT) : ");

        try {
            magasin.modifierPrix(reference, prix);
            System.out.println("Prix modifié avec succès.");
        } catch (ElementIntrouvableException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    static void supprimerProduit(Magasin magasin, Scanner sc) {
        String reference = lireTexte(sc, "Référence : ");

        try {
            magasin.supprimerProduit(reference);
            System.out.println("Produit supprimé avec succès.");
        } catch (ElementIntrouvableException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    static void ajouterClient(Magasin magasin, Scanner sc) {
        System.out.println("=== NOUVEAU CLIENT ===");
        String email = lireTexte(sc, "Email : ");
        String nom = lireTexte(sc, "Nom : ");
        String prenom = lireTexte(sc, "Prénom : ");

        try {
            magasin.ajouterClient(new Client(email, nom, prenom));
            System.out.println("Client ajouté avec succès.");
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    static void vendreProduit(Magasin magasin, Scanner sc) {
        System.out.println("=== NOUVELLE VENTE ===");
        String email = lireTexte(sc, "Email du client : ");
        String reference = lireTexte(sc, "Référence du produit : ");
        int quantite = lireEntier(sc, "Quantité : ");

        try {
            double montant = magasin.vendre(email, reference, quantite);
            System.out.println("Vente enregistrée avec succès.");
            System.out.println("Montant : " + String.format("%.2f", montant) + " DT");
        } catch (ElementIntrouvableException e) {
            System.out.println("Erreur : " + e.getMessage());
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    static int lireEntier(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String saisie = sc.nextLine().trim();
            try {
                return Integer.parseInt(saisie);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un nombre entier.");
            }
        }
    }

    static double lireDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String saisie = sc.nextLine().trim();
            try {
                return Double.parseDouble(saisie.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un nombre décimal.");
            }
        }
    }

    static String lireTexte(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String saisie = sc.nextLine().trim();
            if (!saisie.isEmpty()) {
                return saisie;
            }
            System.out.println("Erreur : la saisie ne peut pas être vide.");
        }
    }
}
