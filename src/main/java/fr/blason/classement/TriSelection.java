package fr.blason.classement;

import java.util.Arrays;

/**
 * Lot 2 « Le classement » : classer les moyennes pour le jury, avec le tri par sélection écrit à la main
 * (cours, chapitre 2). Interdit d'utiliser Arrays.sort ou tout autre tri tout fait.
 */
public class TriSelection {

    /**
     * Indice de la plus petite valeur du tableau, en cherchant à partir de l'indice debut.
     * À COMPLÉTER.
     */
    public static int indiceDuMinimum(double[] tableau, int debut) {
        int indiceMin = debut;
        for (int i = debut + 1; i < tableau.length; i++) {
            if (tableau[i] < tableau[indiceMin]) {
                indiceMin = i;
            }
        }
        return indiceMin;
    }
     /**
     * Échange le contenu des cases i et j.
     */
    public static void echanger(double[] tableau, int i, int j) {
        double temporaire = tableau[i];
        tableau[i] = tableau[j];
        tableau[j] = temporaire;
    }

    /**
     * Trie le tableau par ordre croissant, sur place (tri par sélection).
     * À COMPLÉTER.
     */
    public static void trierCroissant(double[] tableau) {
        for (int i = 0 ; i < tableau.length ; i++){
            int indiceMin = indiceDuMinimum(tableau,i);
            echanger(tableau,i,indiceDuMinimum(tableau, i));
        }
    }




    /**
     * NOUVEAU tableau trié par ordre décroissant (la meilleure moyenne d'abord) ; le tableau reçu n'est pas modifié.
     * À COMPLÉTER.
     */
    public static double[] classementDecroissant(double[] moyennes) {

        double[] copie = moyennes.clone();
        for (int i = 0; i < copie.length - 1; i--) {
            int indiceMax = indiceDuMaximum(copie, i);
            double temp = copie[i];
            copie[i] = copie[indiceMax] ;
            copie[indiceMax] = temp;
        }
        return copie;
    }
}
