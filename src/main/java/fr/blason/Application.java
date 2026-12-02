package fr.blason;

import fr.blason.classement.TriRapide;
import fr.blason.classement.TriSelection;
import fr.blason.donnees.DonneesEcole;
import fr.blason.groupes.Groupes;
import fr.blason.groupes.Recursivite;
import fr.blason.jury.Recherche;
import fr.blason.jury.Statistiques;
import fr.blason.trajets.Itineraire;
import fr.blason.trajets.PlanEcole;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Console de la grande journée de fin d'année. NE PAS MODIFIER CE FICHIER : elle utilise vos méthodes et affiche
 * des résultats justes dès que vos méthodes sont justes.
 * Lancement : mvn compile exec:java (ou le bouton « Run » de votre éditeur sur cette classe).
 */
public final class 1Application {

    private Application() {
    }

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in, "UTF-8");
        System.out.println("=================================================");
        System.out.println("  Opération Blason · La grande journée");
        System.out.println("  " + Recursivite.compteARebours(3));
        System.out.println("=================================================");
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            if (!clavier.hasNextLine()) {
                break;
            }
            String choix = clavier.nextLine().trim();
            try {
                switch (choix) {
                    case "1" -> resultatsDuJury();
                    case "2" -> rechercherEtudiant(clavier);
                    case "3" -> classementDuJury();
                    case "4" -> defiCode();
                    case "5" -> groupesDeProjet();
                    case "6" -> guiderVisiteur(clavier);
                    case "7" -> sortieEnCar();
                    case "0" -> continuer = false;
                    default -> System.out.println("Choix inconnu : tapez un chiffre de 0 à 7.");
                }
            } catch (RuntimeException | StackOverflowError erreur) {
                // Une méthode de l'équipe a planté : la console continue et indique quoi regarder
                System.out.println("⚠ Une de vos méthodes a planté (" + erreur.getClass().getSimpleName() + ") : "
                        + "lancez les tests unitaires pour trouver laquelle.");
            }
        }
        System.out.println("Bonne fin de journée ! — Delphine");
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("1. Résultats du jury (Delphine)");
        System.out.println("2. Retrouver un étudiant par son numéro (Valérie)");
        System.out.println("3. Classement des moyennes (le jury)");
        System.out.println("4. Défi code : classement et podium (Robin)");
        System.out.println("5. Groupes du projet commun (Delphine)");
        System.out.println("6. Guider un visiteur dans l'école (Valérie)");
        System.out.println("7. Sortie en car : trajet le plus rapide (François)");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private static void resultatsDuJury() {
        System.out.println("--- Résultats du jury ---");
        double[] moyennes = moyennesDeTousLesEtudiants();
        for (int i = 0; i < DonneesEcole.ETUDIANTS.length; i++) {
            double[] notes = DonneesEcole.NOTES[i];
            System.out.printf("%-15s moyenne %5.2f  meilleure note %5.2f  mention %s%n",
                    DonneesEcole.ETUDIANTS[i], moyennes[i], Statistiques.meilleureNote(notes), Statistiques.mention(moyennes[i]));
        }
        System.out.println("Étudiants admis (moyenne >= 10) : " + Statistiques.nombreAdmis(moyennes, 10) + " sur " + moyennes.length);
        System.out.println("Moyennes entre 12 et 14 : " + Statistiques.nombreDeNotesEntre(moyennes, 12, 14));
        System.out.printf("Moyenne de la promotion : %.2f%n", Statistiques.moyenne(moyennes));
    }

    private static void rechercherEtudiant(Scanner clavier) {
        System.out.print("Numéro d'étudiant : ");
        String saisie = clavier.nextLine().trim();
        int numero;
        try {
            numero = Integer.parseInt(saisie);
        } catch (NumberFormatException erreur) {
            System.out.println("« " + saisie + " » n'est pas un numéro.");
            return;
        }
        int indice = Recherche.rechercheBinaire(DonneesEcole.NUMEROS, numero);
        int essais = Recherche.nombreEssais(DonneesEcole.NUMEROS, numero);
        if (indice == -1) {
            System.out.println("Aucun étudiant n'a le numéro " + numero + " (" + essais + " essais).");
        } else {
            System.out.println("Trouvé en " + essais + " essais : " + DonneesEcole.ETUDIANTS[indice]);
        }
        System.out.println("(La recherche simple, elle, renvoie l'indice " + Recherche.rechercheSimple(DonneesEcole.NUMEROS, numero) + ".)");
    }

    private static void classementDuJury() {
        System.out.println("--- Classement des moyennes ---");
        double[] classement = TriSelection.classementDecroissant(moyennesDeTousLesEtudiants());
        for (int rang = 0; rang < classement.length; rang++) {
            System.out.printf("%2d. %5.2f%n", rang + 1, classement[rang]);
        }
    }

    private static void defiCode() {
        System.out.println("--- Défi code ---");
        List<Integer> scores = DonneesEcole.SCORES_DEFI;
        System.out.println("Scores dans l'ordre d'arrivée : " + scores);
        System.out.println("Scores triés : " + TriRapide.trier(scores));
        System.out.println("Médiane : " + TriRapide.mediane(scores));
        System.out.println("Podium : " + TriRapide.podium(scores, 3));
    }

    private static void groupesDeProjet() {
        System.out.println("--- Groupes du projet commun ---");
        int[] effectifs = DonneesEcole.EFFECTIFS_PROMOTIONS;
        System.out.println("Effectifs des promotions : " + effectifs[0] + ", " + effectifs[1] + ", " + effectifs[2]
                + " (total " + Recursivite.somme(effectifs, 0) + ", la plus grande : " + Recursivite.maximum(effectifs, 0) + ")");
        System.out.println("Taille des groupes : " + Groupes.tailleDesGroupes(effectifs));
        System.out.println("Nombre de groupes : " + Groupes.nombreDeGroupes(effectifs));
        System.out.println("Les ateliers « tous les 4 jours » et « tous les 6 jours » se retrouvent tous les "
                + Groupes.ppcm(4, 6) + " jours.");
        System.out.println("Combinaisons de salles possibles (2 puissance 5) : " + Recursivite.puissance(2, 5));
        System.out.println("Promotions de 24 étudiants : " + Recursivite.compterOccurrences(effectifs, 0, 24));
    }

    private static void guiderVisiteur(Scanner clavier) {
        Map<String, List<String>> plan = DonneesEcole.PLAN;
        System.out.println("Salles : " + plan.keySet());
        System.out.print("Salle à rejoindre depuis l'accueil : ");
        String salle = clavier.nextLine().trim();
        if (!PlanEcole.existeChemin(plan, "Accueil", salle)) {
            System.out.println("Impossible de rejoindre « " + salle + " » depuis l'accueil.");
            return;
        }
        System.out.println("Chemin : " + String.join(" → ", PlanEcole.chemin(plan, "Accueil", salle))
                + " (" + PlanEcole.distance(plan, "Accueil", salle) + " portes)");
        System.out.println("Salles à 2 portes ou moins de l'accueil : " + PlanEcole.nombreDeSallesProches(plan, "Accueil", 2));
    }

    private static void sortieEnCar() {
        System.out.println("--- Sortie en car ---");
        Map<String, Map<String, Integer>> routes = DonneesEcole.ROUTES;
        System.out.println("Durées depuis l'école : " + Itineraire.durees(routes, "École"));
        List<String> trajet = Itineraire.itineraire(routes, "École", "Parc");
        System.out.println("Trajet le plus rapide : " + String.join(" → ", trajet)
                + " (" + Itineraire.dureeTotale(routes, trajet) + " minutes)");
        System.out.println("Trajet direct par la gare et le lac : "
                + Itineraire.dureeTotale(routes, List.of("École", "Gare", "Lac", "Parc")) + " minutes");
    }

    private static double[] moyennesDeTousLesEtudiants() {
        double[] moyennes = new double[DonneesEcole.NOTES.length];
        for (int i = 0; i < DonneesEcole.NOTES.length; i++) {
            moyennes[i] = Statistiques.moyenne(DonneesEcole.NOTES[i]);
        }
        return moyennes;
    }
}
