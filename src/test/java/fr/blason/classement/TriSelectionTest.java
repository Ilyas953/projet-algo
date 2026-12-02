package fr.blason.classement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Lot 2 « Le classement » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 2 · Tri par sélection des moyennes")
class TriSelectionTest {

    private static final double PRECISION = 0.0001;

    @Test
    @DisplayName("indiceDuMinimum : à partir de debut seulement, sans modifier le tableau")
    void indiceDuMinimum() {
        double[] moyennes = {14, 9, 17, 11, 8, 12};
        assertEquals(4, TriSelection.indiceDuMinimum(moyennes, 0), "Dans {14, 9, 17, 11, 8, 12}, le plus petit (8) est à l'indice 4.");
        assertEquals(5, TriSelection.indiceDuMinimum(moyennes, 5), "En partant de la dernière case, le minimum est cette case.");
        assertEquals(2, TriSelection.indiceDuMinimum(new double[] {1, 9, 3, 7}, 1), "À partir de l'indice 1 dans {1, 9, 3, 7}, le minimum est 3 (indice 2).");
        assertArrayEquals(new double[] {14, 9, 17, 11, 8, 12}, moyennes, PRECISION, "indiceDuMinimum ne doit pas modifier le tableau.");
    }

    @Test
    @DisplayName("echanger : les deux valeurs sont conservées")
    void echanger() {
        double[] tableau = {1, 2, 3, 4};
        TriSelection.echanger(tableau, 0, 3);
        assertArrayEquals(new double[] {4, 2, 3, 1}, tableau, PRECISION, "Échanger les cases 0 et 3 de {1, 2, 3, 4} donne {4, 2, 3, 1}.");
        TriSelection.echanger(tableau, 2, 2);
        assertArrayEquals(new double[] {4, 2, 3, 1}, tableau, PRECISION, "Échanger une case avec elle-même ne change rien.");
    }

    @Test
    @DisplayName("trierCroissant : tableaux variés, doublons et tableau vide")
    void trierCroissant() {
        double[] moyennes = {14, 9, 17, 11, 8, 12};
        TriSelection.trierCroissant(moyennes);
        assertArrayEquals(new double[] {8, 9, 11, 12, 14, 17}, moyennes, PRECISION, "{14, 9, 17, 11, 8, 12} trié donne {8, 9, 11, 12, 14, 17}.");
        Random hasard = new Random(42);
        for (int essai = 0; essai < 50; essai++) {
            double[] tableau = new double[hasard.nextInt(25)];
            for (int i = 0; i < tableau.length; i++) {
                tableau[i] = hasard.nextInt(40) / 2.0;
            }
            double[] attendu = tableau.clone();
            Arrays.sort(attendu);
            String avant = Arrays.toString(tableau);
            TriSelection.trierCroissant(tableau);
            assertArrayEquals(attendu, tableau, PRECISION, "Le tri de " + avant + " est incorrect.");
        }
    }

    @Test
    @DisplayName("classementDecroissant : nouveau tableau, de la meilleure à la moins bonne moyenne")
    void classementDecroissant() {
        double[] moyennes = {14, 9, 17, 11, 8, 12};
        double[] classement = TriSelection.classementDecroissant(moyennes);
        assertArrayEquals(new double[] {17, 14, 12, 11, 9, 8}, classement, PRECISION, "Le classement de {14, 9, 17, 11, 8, 12} est {17, 14, 12, 11, 9, 8}.");
        assertArrayEquals(new double[] {14, 9, 17, 11, 8, 12}, moyennes, PRECISION, "Le tableau reçu ne doit pas être modifié : travaillez sur une copie.");
        assertEquals(0, TriSelection.classementDecroissant(new double[0]).length, "Le classement d'un tableau vide est un tableau vide.");
    }
}
