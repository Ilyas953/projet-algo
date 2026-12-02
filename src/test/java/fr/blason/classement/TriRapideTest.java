package fr.blason.classement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Lot 2 « Le classement » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 2 · Tri rapide des scores du défi code")
@Timeout(20)
class TriRapideTest {

    private static final List<Integer> SCORES = List.of(33, 10, 15, 7, 42, 15, 3);

    @Test
    @DisplayName("petits : valeurs inférieures ou égales au pivot, doublons compris")
    void petits() {
        assertEquals(List.of(10, 15, 7, 15, 3), TriRapide.petits(SCORES, 15),
                "petits({33, 10, 15, 7, 42, 15, 3}, 15) donne [10, 15, 7, 15, 3] : les valeurs ÉGALES au pivot sont gardées.");
        assertEquals(List.of(), TriRapide.petits(List.of(), 5), "Une liste vide donne une liste vide.");
    }

    @Test
    @DisplayName("grands : valeurs strictement supérieures au pivot")
    void grands() {
        assertEquals(List.of(33, 42), TriRapide.grands(SCORES, 15), "grands({33, 10, 15, 7, 42, 15, 3}, 15) donne [33, 42].");
        assertEquals(List.of(), TriRapide.grands(List.of(1, 2), 5), "Aucune valeur au-dessus de 5 : liste vide.");
    }

    @Test
    @DisplayName("trier : petites listes, doublons, et 100 000 scores")
    void trier() {
        assertEquals(List.of(3, 7, 10, 15, 15, 33, 42), TriRapide.trier(SCORES), "{33, 10, 15, 7, 42, 15, 3} trié donne [3, 7, 10, 15, 15, 33, 42].");
        assertEquals(List.of(), TriRapide.trier(List.of()), "Une liste vide est déjà triée.");
        assertEquals(List.of(5), TriRapide.trier(List.of(5)), "Une liste d'un élément est déjà triée.");
        Random hasard = new Random(7);
        List<Integer> grosse = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            grosse.add(hasard.nextInt(1_000_000));
        }
        List<Integer> copie = new ArrayList<>(grosse);
        long debut = System.nanoTime();
        List<Integer> triee = TriRapide.trier(grosse);
        long duree = System.nanoTime() - debut;
        assertEquals(copie, grosse, "trier ne doit pas modifier la liste reçue.");
        Collections.sort(copie);
        assertEquals(copie, triee, "100 000 scores ne sont pas bien triés.");
        assertTrue(duree < 5_000_000_000L, "100 000 scores doivent être triés en moins de 5 secondes : triez petits et grands séparément (récursivité).");
    }

    @Test
    @DisplayName("mediane : nombre impair, nombre pair, liste vide")
    void mediane() {
        assertEquals(15, TriRapide.mediane(SCORES), 0.0001, "La médiane de {33, 10, 15, 7, 42, 15, 3} est 15 (valeur du milieu une fois triée).");
        assertEquals(12.5, TriRapide.mediane(List.of(20, 10, 15, 5)), 0.0001, "Avec 4 scores {5, 10, 15, 20}, la médiane est (10 + 15) / 2 = 12.5.");
        assertEquals(0, TriRapide.mediane(List.of()), 0.0001, "Une liste vide donne 0.");
    }

    @Test
    @DisplayName("podium : les n meilleurs scores, du plus grand au plus petit")
    void podium() {
        assertEquals(List.of(42, 33, 15), TriRapide.podium(SCORES, 3), "Le podium de {33, 10, 15, 7, 42, 15, 3} est [42, 33, 15].");
        assertEquals(List.of(9, 4), TriRapide.podium(List.of(4, 9), 3), "Avec 2 scores seulement, le podium a 2 marches.");
        assertEquals(List.of(), TriRapide.podium(SCORES, 0), "Un podium de 0 place est vide.");
    }
}
