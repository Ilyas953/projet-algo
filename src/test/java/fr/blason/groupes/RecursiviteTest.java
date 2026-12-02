package fr.blason.groupes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Lot 3 « Les groupes » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 3 · Récursivité")
class RecursiviteTest {

    @Test
    @DisplayName("compteARebours (fourni) : le modèle à suivre")
    void compteARebours() {
        assertEquals("3 2 1 Ouverture !", Recursivite.compteARebours(3));
        assertEquals("Ouverture !", Recursivite.compteARebours(0));
    }

    @Test
    @DisplayName("somme : à partir de debut, 0 quand il ne reste plus rien")
    void somme() {
        assertEquals(72, Recursivite.somme(new int[] {24, 18, 30}, 0), "somme({24, 18, 30}, 0) vaut 72.");
        assertEquals(48, Recursivite.somme(new int[] {24, 18, 30}, 1), "somme({24, 18, 30}, 1) commence à l'indice 1 : 18 + 30 = 48.");
        assertEquals(0, Recursivite.somme(new int[0], 0), "La somme d'un tableau vide vaut 0.");
    }

    @Test
    @DisplayName("puissance : tout nombre à la puissance 0 vaut 1")
    void puissance() {
        assertEquals(1024, Recursivite.puissance(2, 10), "2 puissance 10 vaut 1024.");
        assertEquals(1, Recursivite.puissance(7, 0), "7 puissance 0 vaut 1 (cas de base).");
        assertEquals(-27, Recursivite.puissance(-3, 3), "-3 puissance 3 vaut -27.");
        assertEquals(1L << 40, Recursivite.puissance(2, 40), "2 puissance 40 dépasse un int : le résultat est un long.");
    }

    @Test
    @DisplayName("maximum : valeurs négatives et départ au milieu")
    void maximum() {
        assertEquals(30, Recursivite.maximum(new int[] {24, 18, 30}, 0), "maximum({24, 18, 30}, 0) vaut 30.");
        assertEquals(-3, Recursivite.maximum(new int[] {-3, -8}, 0), "maximum({-3, -8}, 0) vaut -3 : ne partez pas de 0.");
        assertEquals(4, Recursivite.maximum(new int[] {9, 1, 4}, 1), "maximum({9, 1, 4}, 1) vaut 4 : on ignore les cases avant debut.");
        assertEquals(42, Recursivite.maximum(new int[] {42}, 0), "Une seule case est son propre maximum.");
    }

    @Test
    @DisplayName("compterOccurrences : combien de fois une valeur apparaît")
    void compterOccurrences() {
        int[] effectifs = {24, 18, 24, 30, 24};
        assertEquals(3, Recursivite.compterOccurrences(effectifs, 0, 24), "24 apparaît 3 fois dans {24, 18, 24, 30, 24}.");
        assertEquals(2, Recursivite.compterOccurrences(effectifs, 1, 24), "À partir de l'indice 1, 24 apparaît 2 fois.");
        assertEquals(0, Recursivite.compterOccurrences(effectifs, 0, 12), "12 n'apparaît pas.");
        assertEquals(0, Recursivite.compterOccurrences(new int[0], 0, 24), "Un tableau vide ne contient rien.");
    }
}
