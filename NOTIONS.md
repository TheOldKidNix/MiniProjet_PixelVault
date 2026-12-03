# Pourquoi ces choix — PixelVault

| Choix | Pourquoi |
|---|---|
| Attributs `private` + getters/setters | Protéger les données et valider prix, stock, email : un prix ou un stock négatif ne peut pas entrer. |
| Héritage `Produit` → `Jeu`, `Console` | Éviter de répéter `reference`, `titre`, `prix`, `stock`. |
| Héritage `Personne` → `Client`, `Employe` | Éviter de répéter `email`, `nom`, `prenom`. |
| Classes abstraites | Un produit ou une personne générique n'existe pas : on ne crée que des objets concrets. |
| `getType()` abstraite | Chaque fille doit donner son type ; il sert au `toString()` et aux statistiques. |
| Interface `Vendable` | Contrat minimal : tout objet vendable donne son prix, même si le code ne connaît pas sa classe exacte. |
| Interface plutôt que classe abstraite | `Vendable` n'a pas d'état ; une classe peut implémenter plusieurs interfaces. |
| `ArrayList<Produit>` | Une seule liste peut contenir des jeux et des consoles ; le type réel choisit le bon comportement (polymorphisme). |
| `@Override` | Le compilateur vérifie qu'on redéfinit bien une méthode existante ; évite les fautes de frappe. |
| Deux constructeurs `Jeu` | Le genre est optionnel : même nom, paramètres différents (surcharge). |
| `this(...)` | Réutiliser le constructeur complet au lieu de recopier l'initialisation. |
| `super(...)` | Initialiser la partie héritée avant les champs de la fille. |
| `while` + `switch` | Menu qui se répète jusqu'à 0 ; le `switch` associe un cas à une action. |
| `try/catch` | Afficher une erreur propre au lieu de laisser le programme planter. |
| `finally` | Fermer le `Scanner` dans tous les cas. |
| `throw` | Lever l'erreur au moment où elle est détectée. |
| `throws` | Prévenir l'appelant qu'il doit gérer `ElementIntrouvableException`. |
| Exception vérifiée | `ElementIntrouvableException` : le compilateur oblige l'appelant à la gérer. |
| Exception non vérifiée | `DonneeInvalideException` : erreur de donnée, le `catch` n'est pas obligatoire. |
| `NumberFormatException` | Exception prédéfinie pour une saisie non numérique, capturée dans les helpers. |
| `ArrayList` | Liste dynamique et ordonnée : ajout, parcours et suppression simples. |
| `HashMap` | Clé unique → valeur : parfait pour compter les produits par type. |
| Méthode vs procédure | `vendre()` retourne un montant ; `afficherProduits()` ne retourne rien. Chaque méthode a un rôle clair. |
| `main` courte | Crée le magasin, charge les données, appelle le menu : le point d'entrée reste lisible. |
| `static` | `main` et les helpers de saisie n'ont pas besoin d'un objet. |

Règle simple : chaque choix sert à éviter une répétition, protéger les données ou rendre le code lisible.
