# Opération Blason · La grande journée

> **Delphine** : « Demain, c'est la grande journée de fin d'année : jury, défi code, projet commun entre promotions,
> portes ouvertes et sortie en car. L'application qui doit tout gérer est presque prête… presque. Kevin est passé
> par là. Votre équipe a la journée pour la remettre d'aplomb. »

Ce projet met en pratique **tout le cours « Algorithmique : les bases en Java »** d'EduVibe : boucles et tableaux,
recherche binaire, tri par sélection, récursivité, algorithme d'Euclide, tri rapide, parcours en largeur et
algorithme de Dijkstra. Vous travaillez en **équipe de 4**, pendant **15 heures au moins**.

---

## 1. Ce que vous devez faire

Le code contient trois sortes de problèmes :

| Problème | Comment le reconnaître | Ce qu'il faut faire |
|---|---|---|
| **Méthode vierge** | Son commentaire dit « À COMPLÉTER » | Écrire l'algorithme |
| **Méthode incorrecte** | Rien ne l'indique : ce sont les **tests** qui échouent | Trouver l'erreur et la corriger |
| **Méthode parasite** | Ajoutée par Kevin, elle ne sert à rien ou triche (tri tout fait, hasard…) | La **supprimer** |

Et pour **chaque méthode que vous corrigez ou complétez**, ajoutez dans son commentaire le tag :

```java
/**
 * Moyenne des notes ; 0 si le tableau est vide.
 * IMPACT EQUIPE : Léa — somme dans un double et tableau vide traité avant la division.
 */
public static double moyenne(double[] notes) {
```

Le format est **`IMPACT EQUIPE : <votre prénom> — <ce que vous avez fait>`**. Un test vérifie sa présence.

### Les règles
- ❌ **Ne modifiez pas** `Application.java` (la console), `DonneesEcole.java` (les données), `pom.xml` ni les
  fichiers de `src/test` (les tests). Je le vérifierai avec Git.
- ❌ Ne renommez pas les méthodes et ne changez pas leurs paramètres : la console et les tests s'en servent.
- ❌ Pas de tri tout fait (`Arrays.sort`, `Collections.sort`…) : vous écrivez les algorithmes du cours.
- ❌ Pas de boucle dans `Recursivite.java` ni dans `Groupes.pgcd` : ce sont des méthodes récursives.
- ✅ Vous pouvez ajouter vos propres méthodes `private` si cela vous aide (avec le tag, elles aussi).

---

## 2. Les quatre lots 

| Lot | Fichiers | Chapitres du cours |
|---|---|---|
| **1. Le jury** (Delphine, Valérie) | `jury/Statistiques.java`, `jury/Recherche.java` | 0 et 1 : bases, recherche binaire |
| **2. Le classement** (le jury, Robin) | `classement/TriSelection.java`, `classement/TriRapide.java` | 2 et 5 : tri par sélection, tri rapide |
| **3. Les groupes** (Delphine) | `groupes/Groupes.java`, `groupes/Recursivite.java` | 3 et 4 : récursivité, Euclide |
| **4. Les trajets** (Valérie, François) | `trajets/PlanEcole.java`, `trajets/Itineraire.java` | 6 et 7 : parcours en largeur, Dijkstra |

**Toute l'équipe est responsable du projet** : relisez le code des autres,
entraidez-vous, et terminez ensemble les règles communes (`ConventionsTest`). Chacun doit être capable d'expliquer le code d'une autre personne.

---

## 3. Installer et lancer le projet

**Il vous faut** : un JDK 17 ou plus récent, et IntelliJ IDEA Community (recommandé) ou VS Code avec
l'« Extension Pack for Java ».

1. Récupérez le dépôt de l'équipe (voir la partie Git ci-dessous) et ouvrez le dossier dans votre éditeur :
   il reconnaît tout seul un projet **Maven** (fichier `pom.xml`).
2. **Lancer les tests** : clic droit sur le dossier `src/test/java` → « Run All Tests »
   (ou, avec Maven installé, `mvn test` dans un terminal).
3. **Lancer la console** : ouvrez `Application.java` et cliquez sur ▶ à côté de `main`
   (ou `mvn compile exec:java`).

Au départ, **presque tous les tests sont rouges** : c'est normal ! Chaque test a un nom en français et un message
qui explique ce qui est attendu. Votre objectif : **tout passer au vert**.

> 💡 Méthode conseillée : lisez le message du test qui échoue, relisez le chapitre du cours, déroulez l'algorithme
> **à la main sur papier** avec l'exemple du test, puis codez. La console vous montre ensuite le résultat « en vrai ».

---

## 4. Git est obligatoire

1. **Un membre** crée le dépôt de l'équipe sur GitLab (ou GitHub), y pousse ce projet tel quel
   (`git init`, `git add .`, `git commit -m "chore: projet de départ"`, puis `git push`), et invite les trois autres.
2. **Chacun** clone le dépôt et travaille sur **sa branche** : `feature/lot-1-jury`, `feature/lot-2-classement`,
   `feature/lot-3-groupes`, `feature/lot-4-trajets`.
3. **Un commit par méthode** corrigée, complétée ou supprimée, au format Conventional Commits, en français :
   - `fix(jury): moyenne juste avec des notes à virgule et un tableau vide`
   - `feat(trajets): distance minimale avec le parcours en largeur`
   - `refactor(classement): supprime trierAvecJava, méthode parasite`
4. Quand votre lot est terminé (ses tests sont verts), ouvrez une **merge request** vers `main`.
   **Un autre membre la relit** avant de la fusionner.
5. À la fin : `main` contient tout, tous les tests sont verts, et l'équipe pose le tag `v1.0`.

Ne poussez jamais le dossier `target/` (il est déjà exclu par le fichier `.gitignore`).

---

## 5. Terminé quand…

- ✅ tous les tests sont verts sur la branche `main` (79 tests) ;
- ✅ la console affiche des résultats justes pour les 7 choix du menu ;
- ✅ chaque membre a ses commits, sa branche et au moins une merge request relue par un autre membre ;
- ✅ le tag `v1.0` est posé, et l'équipe présente sa console en 5 minutes.

Bon courage ! — *François*
# projet-algo
