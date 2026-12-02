package fr.blason.trajets;

import fr.blason.donnees.DonneesEcole;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Lot 4 « Les trajets » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 4 · Plan de l'école (parcours en largeur)")
@Timeout(10)
class PlanEcoleTest {

    private static final Map<String, List<String>> PLAN = DonneesEcole.PLAN;

    @Test
    @DisplayName("existeChemin : salles lointaines, salle isolée, salle inconnue")
    void existeChemin() {
        assertTrue(PlanEcole.existeChemin(PLAN, "Accueil", "Couloir A"), "Le couloir A est voisin de l'accueil.");
        assertTrue(PlanEcole.existeChemin(PLAN, "Accueil", "Salle serveur"), "La salle serveur est loin de l'accueil (4 portes), mais un chemin existe.");
        assertTrue(PlanEcole.existeChemin(PLAN, "Accueil", "Accueil"), "On est déjà arrivé quand le départ est l'arrivée.");
        assertFalse(PlanEcole.existeChemin(PLAN, "Accueil", "Local technique"), "Le local technique n'a aucune porte : aucun chemin.");
        assertFalse(PlanEcole.existeChemin(PLAN, "Accueil", "Piscine"), "Une salle absente du plan n'est pas atteignable.");
    }

    @Test
    @DisplayName("distance : nombre minimal de portes")
    void distance() {
        Object[][] cas = {{"Accueil", 0}, {"Salle 101", 2}, {"Labo", 3}, {"Salle 201", 3}, {"Amphithéâtre", 3}, {"Salle serveur", 4}, {"Local technique", -1}, {"Piscine", -1}};
        for (Object[] c : cas) {
            assertEquals((int) c[1], PlanEcole.distance(PLAN, "Accueil", (String) c[0]), "De l'accueil à « " + c[0] + " » : " + c[1] + " porte(s) au minimum.");
        }
    }

    @Test
    @DisplayName("distance : un grand campus de 300 × 300 salles")
    void distanceGrandCampus() {
        Map<String, List<String>> grille = new HashMap<>();
        for (int i = 0; i < 300; i++) {
            for (int j = 0; j < 300; j++) {
                List<String> voisines = new ArrayList<>();
                if (i > 0) voisines.add((i - 1) + "," + j);
                if (i < 299) voisines.add((i + 1) + "," + j);
                if (j > 0) voisines.add(i + "," + (j - 1));
                if (j < 299) voisines.add(i + "," + (j + 1));
                grille.put(i + "," + j, voisines);
            }
        }
        assertEquals(598, PlanEcole.distance(grille, "0,0", "299,299"), "D'un coin à l'autre d'une grille de 300 × 300 salles : 598 portes.");
    }

    @Test
    @DisplayName("chemin : les salles traversées, dans l'ordre")
    void chemin() {
        assertEquals(List.of("Accueil", "Couloir A", "Salle 102", "Labo", "Salle serveur"), PlanEcole.chemin(PLAN, "Accueil", "Salle serveur"),
                "Le chemin le plus court vers la salle serveur passe par le couloir A, la salle 102 et le labo.");
        assertEquals(List.of("Accueil"), PlanEcole.chemin(PLAN, "Accueil", "Accueil"), "Le chemin de l'accueil à lui-même est [Accueil].");
        assertEquals(List.of(), PlanEcole.chemin(PLAN, "Accueil", "Local technique"), "Aucun chemin : liste vide.");
    }

    @Test
    @DisplayName("nombreDeSallesProches : salles à maxPortes portes ou moins, départ non compris")
    void nombreDeSallesProches() {
        assertEquals(2, PlanEcole.nombreDeSallesProches(PLAN, "Accueil", 1), "À 1 porte de l'accueil : couloir A et cafétéria.");
        assertEquals(6, PlanEcole.nombreDeSallesProches(PLAN, "Accueil", 2), "À 2 portes ou moins de l'accueil : 6 salles.");
        assertEquals(10, PlanEcole.nombreDeSallesProches(PLAN, "Accueil", 10), "Toutes les salles reliées à l'accueil : 10.");
        assertEquals(0, PlanEcole.nombreDeSallesProches(PLAN, "Local technique", 5), "Depuis le local technique, aucune salle.");
    }
}
