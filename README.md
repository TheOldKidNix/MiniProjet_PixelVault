# PixelVault

Mini-projet Java POO (LCE2, 2026-2027) : application console de gestion
d'une boutique de jeux vidéo.

## Fonctionnalités

- ajouter, afficher, rechercher, modifier et supprimer des jeux et des consoles
- ajouter et afficher des clients
- vendre un produit avec contrôle du stock
- statistiques : stock, chiffre d'affaires, répartition par type, meilleur client
- afficher le personnel

## Structure

    Vendable (interface)
      └── Produit (abstract)
            ├── Jeu
            └── Console

    Personne (abstract)
      ├── Client
      └── Employe

    Magasin
    Main

## Compilation et exécution

    javac -encoding UTF-8 -d build src/projet/*.java
    java -cp build projet.Main

## Notions utilisées

Voir [NOTIONS.md](NOTIONS.md) pour les explications simples, les questions probables et les réponses.

héritage, classes abstraites, interface, encapsulation, polymorphisme,
surcharge, redéfinition, Scanner, exceptions, ArrayList, HashMap.
