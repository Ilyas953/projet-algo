package fr.blason.groupes;

/**
 * Lot 3 « Les groupes » : petits calculs pour l'organisation de la journée, tous RÉCURSIFS (cours, chapitre 3).
 * Règle : aucune boucle (for, while) dans ce fichier.
 */
public class Recursivite {

    /** Compte à rebours de l'ouverture des portes : « 3 2 1 Ouverture ! » pour n = 3 (fourni, à prendre pour modèle). */
    public static String compteARebours(int n) {
        if (n == 0) {
            return "Ouverture !";
        }
        return n + " " + compteARebours(n - 1);
    }

    /**
     * Somme des cases du tableau à partir de l'indice debut ; 0 s'il ne reste plus de case.
     * À COMPLÉTER.
     */
    public static int somme(int[] tableau, int debut) {
        return 0;
    }

    /**
     * Somme des cases avec une boucle (ajoutée par Kevin : « la récursivité, ça me donne mal à la tête »).
     */
    public static int sommeAvecBoucle(int[] tableau) {
        int total = 0;
        for (int valeur : tableau) {
            total = total + valeur;
        }
        return total;
    }

    /**
     * base à la puissance exposant (exposant positif ou nul) : 2 puissance 10 = 1024.
     */
    public static long puissance(int base, int exposant) {
        if (exposant == 0) {
            return 0;
        }
        return base * puissance(base, exposant - 1);
    }

    /**
     * Plus grande valeur du tableau à partir de l'indice debut (il reste au moins une case).
     * À COMPLÉTER.
     */
    public static int maximum(int[] tableau, int debut) {
        return 0;
    }

    /**
     * Nombre de fois où la valeur apparaît dans le tableau, à partir de l'indice debut.
     * À COMPLÉTER.
     */
    public static int compterOccurrences(int[] tableau, int debut, int valeur) {
        return 0;
    }
}
