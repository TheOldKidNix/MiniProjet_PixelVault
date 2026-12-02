# Notions du projet : PixelVault

Explications simples, avec l'endroit du code et la raison d'utilisation.

## 1. Classe et objet

Une classe est un modèle ; un objet est une instance de ce modèle.

Dans le projet : `Produit`, `Jeu`, `Console`, `Personne`, `Client`, `Employe`, `Magasin`.

Pourquoi : chaque élément de la boutique (produit, client, employé, magasin) devient un objet avec ses données et ses méthodes.

## 2. Encapsulation

Les attributs sont `private`. On y accède par des getters et des setters.

Dans `Produit` : `reference`, `titre`, `prix` et `stock` sont privés. `setPrix` vérifie que le prix est positif, `setStock` vérifie que le stock n'est pas négatif.

Pourquoi : empêcher les valeurs invalides et garder les objets dans un état cohérent.

## 3. Héritage

Une classe fille hérite d'une classe mère.

`Produit` → `Jeu`, `Console`
`Personne` → `Client`, `Employe`

Pourquoi : éviter de répéter `reference`, `titre`, `prix`, `stock` et `email`, `nom`, `prenom`. Les classes filles ajoutent seulement leurs champs propres : plateforme et genre pour un jeu, marque et stockage pour une console, points pour un client, poste pour un employé.

## 4. Classe abstraite

Une classe abstraite ne peut pas être instanciée.

`Produit` et `Personne` sont abstraites.
`Produit` impose la méthode `getType()`.
`Personne` impose la méthode `getRole()`.

Pourquoi : on ne vend pas un « produit » générique et une « personne » générique. La classe mère factorise le code commun et oblige les filles à préciser leur type ou leur rôle.

## 5. Interface

Une interface est un contrat : elle déclare des méthodes sans donner leur code.

`Vendable` déclare `getPrix()`. `Produit` implémente `Vendable`.

Pourquoi : tout objet vendable doit pouvoir donner son prix. Le reste du code peut manipuler un produit sans connaître son type exact. Une classe peut implémenter plusieurs interfaces, alors qu'elle ne peut hériter que d'une seule classe.

## 6. Polymorphisme

Une référence de type mère peut désigner un objet d'une classe fille.

`Magasin` garde une `ArrayList<Produit> produits`. La boucle appelle `produit.getType()` et `produit.toString()`. À l'exécution, c'est la version de `Jeu` ou de `Console` qui s'exécute.

`Personne.toString()` appelle `getRole()` : un `Client` affiche « Client », un `Employe` affiche « Employé ».

Pourquoi : traiter tous les produits de la même façon, sans faire de `if` sur le type.

## 7. Surcharge

Surcharger signifie avoir plusieurs méthodes ou constructeurs de même nom avec des paramètres différents.

`Jeu` a deux constructeurs :
- `Jeu(reference, titre, prix, stock, plateforme)`
- `Jeu(reference, titre, prix, stock, plateforme, genre)`

Le premier met le genre à « Non précisé ».

Pourquoi : permettre de créer un jeu avec ou sans genre, sans changer le nom du constructeur.

## 8. Redéfinition et @Override

Redéfinir signifie réécrire dans la classe fille une méthode de la classe mère avec la même signature.

`Jeu` et `Console` redéfinissent `getType()` et `toString()`.
`Client` et `Employe` redéfinissent `getRole()` et `toString()`.

`@Override` prévient le compilateur : il vérifie qu'une méthode existe bien dans la classe mère avec la même signature.

Pourquoi : chaque classe a son propre affichage et son propre type. `@Override` évite les fautes de frappe dans le nom ou les paramètres.

## 9. Constructeurs, this et super

Un constructeur initialise un objet.

`this(...)` appelle un autre constructeur de la même classe : le constructeur `Jeu` à 5 paramètres appelle celui à 6 paramètres.

`super(...)` appelle le constructeur de la classe mère : `Jeu` appelle le constructeur de `Produit`.

Pourquoi : éviter de recopier l'initialisation et garantir que la partie héritée est correctement initialisée.

## 10. Scanner et menu

`Scanner` lit les données tapées au clavier.

Le menu utilise une boucle `while (choix != 0)` et un `switch (choix)`. Les méthodes `lireEntier`, `lireDouble` et `lireTexte` redemandent la saisie si elle est invalide.

Pourquoi : l'application est interactive. La boucle répète le menu, le `switch` choisit l'action, et les méthodes de saisie évitent les plantages.

## 11. Exceptions

Une exception sert à signaler une erreur.

`ElementIntrouvableException extends Exception` : exception vérifiée. Le compilateur oblige à la capturer avec `catch` ou à la déclarer avec `throws`.
`DonneeInvalideException extends RuntimeException` : exception non vérifiée. Elle signale une donnée invalide (prix négatif, stock insuffisant, email incorrect).

`throw` lève une exception. `throws` la déclare dans la signature d'une méthode.
`try/catch` traite l'erreur. `finally` s'exécute toujours ; dans `main`, il ferme le `Scanner`.

`NumberFormatException` est une exception prédéfinie attrapée dans les méthodes de saisie.

Pourquoi : séparer le fonctionnement normal des erreurs et afficher un message clair au lieu de faire planter le programme.

## 12. Collections

`ArrayList` : liste ordonnée, de taille dynamique, qui accepte les doublons.
`Magasin` utilise `ArrayList<Produit>`, `ArrayList<Client>` et `ArrayList<Employe>`.

`HashMap` : associe une clé à une valeur, avec des clés uniques.
`statistiquesParType()` utilise `HashMap<String, Integer>` pour compter les produits par type.

Pourquoi : `ArrayList` pour ajouter, parcourir et supprimer ; `HashMap` pour associer un type à un nombre.

## 13. Méthodes, procédures et static

Une méthode retourne une valeur : `getPrix()`, `getChiffreAffaires()`, `vendre()`.
Une procédure ne retourne rien : `afficherProduits()`, `menuPrincipal()`, `ajouterProduit()`.

`main` est courte : elle crée le magasin, charge les données puis appelle `menuPrincipal`.

`static` signifie que la méthode appartient à la classe et non à un objet. C'est le cas de `main` et des méthodes de saisie de `Main`.

Pourquoi : découper le code en petites tâches, éviter les répétitions et garder `main` lisible.

## 14. Questions probables du professeur

**Pourquoi `Produit` est-elle abstraite ?**
Parce qu'un produit générique n'existe pas : on vend un jeu ou une console. La classe mère factorise les champs communs et impose `getType()`.

**Quelle est la différence entre une classe abstraite et une interface ?**
Une classe abstraite peut avoir des attributs, un constructeur et du code commun ; on n'en hérite qu'une seule. Une interface est un contrat sans état, et une classe peut en implémenter plusieurs.

**Où est le polymorphisme dans le projet ?**
Dans `ArrayList<Produit>` : la boucle appelle `getType()` et `toString()`, et c'est la version de `Jeu` ou `Console` qui s'exécute. Aussi dans `Personne.toString()`, qui appelle `getRole()`.

**Quelle est la différence entre surcharge et redéfinition ?**
Surcharge : même nom, paramètres différents (les deux constructeurs de `Jeu`).
Redéfinition : même signature dans une classe fille, avec `@Override` (`getType`, `toString`, `getRole`).

**Pourquoi utiliser `@Override` ?**
Pour que le compilateur vérifie qu'on redéfinit bien une méthode existante et pour rendre le code plus lisible.

**Pourquoi deux types d'exceptions ?**
`ElementIntrouvableException` est vérifiée : l'appelant doit la gérer. `DonneeInvalideException` est non vérifiée : c'est une erreur de donnée, souvent une faute de saisie ou de programmation.

**Quelle est la différence entre `throw` et `throws` ?**
`throw` lève l'exception à un endroit précis. `throws` l'annonce dans la signature de la méthode.

**À quoi sert `finally` ?**
À exécuter du code dans tous les cas. Ici, il ferme le `Scanner` à la fin du programme.

**Pourquoi `ArrayList` et `HashMap` ?**
`ArrayList` pour les listes ordonnées de produits, clients et employés. `HashMap` pour compter les produits par type avec une clé unique.

**Pourquoi les attributs sont-ils privés ?**
Pour protéger les données : on passe par les getters et les setters, et les setters vérifient les valeurs. Cela évite un prix négatif ou un stock négatif.

**Que se passe-t-il si on vend plus que le stock ?**
`Magasin.vendre()` lève `DonneeInvalideException`. Le stock n'est pas modifié et le `catch` de `Main` affiche « Stock insuffisant ».

**Pourquoi `getType()` est-elle abstraite ?**
Parce que chaque produit doit donner son propre type : `Jeu` retourne « Jeu », `Console` retourne « Console ». Elle sert aussi au `toString()` et aux statistiques.

**Quel est le rôle de `Magasin` et celui de `Main` ?**
`Magasin` contient les collections et les opérations (ajouter, chercher, vendre, statistiques). `Main` gère l'affichage du menu, la saisie et les appels à `Magasin`.

**Pourquoi n'y a-t-il pas de classe `Vente` ?**
Pour garder le projet minimal : `Magasin.vendre()` calcule le montant, met à jour le stock, les points du client et le chiffre d'affaires. Une classe `Vente` serait la prochaine amélioration pour garder un historique détaillé.

**Pourquoi l'interface `Vendable` ne contient-elle que `getPrix()` ?**
C'est le minimum du contrat : tout objet vendable doit pouvoir donner son prix. On pourrait ajouter d'autres méthodes plus tard sans changer les classes qui l'implémentent déjà.
