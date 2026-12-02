package fr.blason.groupes;

/**
 * Lot 3 « Les groupes » : former les groupes du projet commun entre promotions avec l'algorithme d'Euclide
 * (cours, chapitre 4). Tous les groupes ont la même taille, la plus grande possible, sans mélanger les promotions.
 */
public class Groupes {

    /**
     * PGCD de deux entiers positifs, version RÉCURSIVE de l'algorithme d'Euclide (aucune boucle).
     */
    public static int pgcd(int a, int b) {
        if (b == 0) {
            return b;
        }
        return pgcd(b, a % b);
    }

    /**
     * PGCD « à l'ancienne » : essaie tous les diviseurs en partant du plus petit des deux nombres (écrit par Kevin
     * avant d'avoir entendu parler d'Euclide).
     */
    public static int pgcdLent(int a, int b) {
        for (int diviseur = Math.min(a, b); diviseur > 1; diviseur--) {
            if (a % diviseur == 0 && b % diviseur == 0) {
                return diviseur;
            }
        }
        return 1;
    }

    /**
     * Taille des groupes pour toutes les promotions : le PGCD de tous les effectifs ; 0 si le tableau est vide.
     * À COMPLÉTER.
     */
    public static int tailleDesGroupes(int[] effectifs) {
        return 0;
    }

    /**
     * Nombre total de groupes formés avec cette taille de groupe ; 0 si le tableau est vide.
     * À COMPLÉTER.
     */
    public static int nombreDeGroupes(int[] effectifs) {
        return 0;
    }

    /**
     * PPCM de deux entiers positifs : le plus petit nombre multiple des deux. Deux ateliers qui reviennent tous
     * les a et tous les b jours retombent le même jour tous les PPCM(a, b) jours.
     */
    public static int ppcm(int a, int b) {
        return a * b / pgcd(a, b);
    }
}
