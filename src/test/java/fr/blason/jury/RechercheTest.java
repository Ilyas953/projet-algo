package fr.blason.jury;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Lot 1 « Le jury » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 1 · Recherche d'un étudiant")
@Timeout(10)
class RechercheTest {

    private static final int[] NUMEROS = {3, 8, 15, 21, 42, 57, 63, 78, 91, 99};

    @Test
    @DisplayName("rechercheBinaire : chaque numéro est trouvé, y compris le premier et le dernier")
    void rechercheBinaireTrouveChaqueNumero() {
        for (int i = 0; i < NUMEROS.length; i++) {
            assertEquals(i, Recherche.rechercheBinaire(NUMEROS, NUMEROS[i]),
                    NUMEROS[i] + " est à l'indice " + i + " : quand il ne reste qu'une case (bas == haut), il faut encore la regarder.");
        }
    }

    @Test
    @DisplayName("rechercheBinaire : un numéro absent donne -1, y compris dans un tableau vide")
    void rechercheBinaireAbsent() {
        for (int absent : new int[] {1, 50, 100}) {
            assertEquals(-1, Recherche.rechercheBinaire(NUMEROS, absent), absent + " n'est pas dans le tableau : -1 attendu.");
        }
        assertEquals(-1, Recherche.rechercheBinaire(new int[0], 5), "Dans un tableau vide, la réponse est -1.");
    }

    @Test
    @DisplayName("rechercheBinaire : rapide dans un annuaire d'un million de numéros")
    void rechercheBinaireRapide() {
        int[] annuaire = new int[1_000_000];
        for (int i = 0; i < annuaire.length; i++) {
            annuaire[i] = 2 * i;
        }
        long debut = System.nanoTime();
        for (int essai = 0; essai < 20_000; essai++) {
            int cible = 2 * ((essai * 7919) % annuaire.length);
            assertEquals(cible / 2, Recherche.rechercheBinaire(annuaire, cible), cible + " doit être retrouvé au bon indice.");
        }
        assertTrue(System.nanoTime() - debut < 2_000_000_000L,
                "20 000 recherches dans un million de numéros doivent prendre moins de 2 secondes : coupez le tableau en deux à chaque essai.");
    }

    @Test
    @DisplayName("nombreEssais : les milieux regardés, au plus 20 pour un million")
    void nombreEssais() {
        assertEquals(1, Recherche.nombreEssais(NUMEROS, 42), "42 est le premier milieu regardé : 1 essai.");
        assertEquals(3, Recherche.nombreEssais(NUMEROS, 57), "57 est trouvé au 3e milieu (42, puis 78, puis 57).");
        assertEquals(0, Recherche.nombreEssais(new int[0], 5), "Un tableau vide : aucun milieu regardé.");
        int[] annuaire = new int[1_000_000];
        for (int i = 0; i < annuaire.length; i++) {
            annuaire[i] = i;
        }
        for (int cible : new int[] {0, 499_999, 999_999, -5, 2_000_000}) {
            int essais = Recherche.nombreEssais(annuaire, cible);
            assertTrue(essais >= 1 && essais <= 20, "Pour " + cible + " dans un million de numéros : entre 1 et 20 essais attendus, obtenu " + essais + ".");
        }
    }
}
