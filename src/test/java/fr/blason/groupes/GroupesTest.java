package fr.blason.groupes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Lot 3 « Les groupes » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 3 · Groupes de projet (Euclide)")
class GroupesTest {

    @Test
    @DisplayName("pgcd : exemples du cours et cas de base")
    void pgcd() {
        int[][] cas = {{24, 18, 6}, {18, 24, 6}, {17, 5, 1}, {100, 75, 25}, {7, 0, 7}, {1071, 462, 21}};
        for (int[] c : cas) {
            assertEquals(c[2], Groupes.pgcd(c[0], c[1]), "pgcd(" + c[0] + ", " + c[1] + ") vaut " + c[2] + ".");
        }
    }

    @Test
    @DisplayName("tailleDesGroupes : le PGCD de toutes les promotions")
    void tailleDesGroupes() {
        assertEquals(6, Groupes.tailleDesGroupes(new int[] {24, 18, 30}), "24, 18 et 30 étudiants : groupes de 6.");
        assertEquals(5, Groupes.tailleDesGroupes(new int[] {25, 35, 40, 15}), "25, 35, 40 et 15 étudiants : groupes de 5.");
        assertEquals(12, Groupes.tailleDesGroupes(new int[] {12}), "Une seule promotion de 12 : un groupe de 12.");
        assertEquals(0, Groupes.tailleDesGroupes(new int[0]), "Aucune promotion : 0.");
    }

    @Test
    @DisplayName("nombreDeGroupes : total des groupes formés")
    void nombreDeGroupes() {
        assertEquals(12, Groupes.nombreDeGroupes(new int[] {24, 18, 30}), "24, 18 et 30 en groupes de 6 : 4 + 3 + 5 = 12 groupes.");
        assertEquals(23, Groupes.nombreDeGroupes(new int[] {25, 35, 40, 15}), "25, 35, 40 et 15 en groupes de 5 : 23 groupes.");
        assertEquals(0, Groupes.nombreDeGroupes(new int[0]), "Aucune promotion : 0 groupe (sans division par zéro).");
    }

    @Test
    @DisplayName("ppcm : le plus petit multiple commun")
    void ppcm() {
        assertEquals(12, Groupes.ppcm(4, 6), "ppcm(4, 6) vaut 12.");
        assertEquals(35, Groupes.ppcm(5, 7), "ppcm(5, 7) vaut 35.");
        assertEquals(9, Groupes.ppcm(9, 3), "ppcm(9, 3) vaut 9.");
        assertEquals(1_000_000_000, Groupes.ppcm(1_000_000_000, 500_000_000), "ppcm(1 000 000 000, 500 000 000) vaut 1 000 000 000 : divisez avant de multiplier.");
    }
}
