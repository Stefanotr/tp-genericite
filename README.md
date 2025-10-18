# TP Java – Généricité et Collections

## description
petit projet java pour apprendre :
- les classes et l’héritage (`Media`, `Livre`, `CD`)
- les collections (`List`, `Set`, `Map`)
- les méthodes génériques (`afficherListe`, `filtrer`, `copierCollection`)
- le polymorphisme et les comparateurs (`MediaComparateur`, `LivreComparateur`)

## structure du projet

```
src/
├── Media.java # classe abstraite de base
├── Livre.java # classe concrète pour les livres
├── CD.java # classe concrète pour les cd
├── Membre.java # classe représentant un membre
├── Bibliotheque.java # classe qui gère les collections
├── Utilitaires.java # méthodes génériques (affichage, filtre, copie)
├── MediaComparateur.java # comparateur pour trier les médias
├── LivreComparateur.java # comparateur pour trier les livres
└── Main.java # classe principale avec tous les tests
```

## comment exécuter
ouvrir le projet dans intellij idea
compiler et exécuter la classe `Main`
