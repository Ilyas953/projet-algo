package fr.blason.trajets;

import fr.blason.donnees.DonneesEcole;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/** Lot 4 « Les trajets » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 4 · Sortie en car (Dijkstra)")
@Timeout(10)
class ItineraireTest {

    private static final Map<String, Map<String, Integer>> ROUTES = DonneesEcole.ROUTES;

    @Test
    @DisplayName("plusProche : la ville non traitée à la plus petite durée")
    void plusProche() {
        Map<String, Integer> durees = Map.of("École", 0, "Gare", 6, "Mairie", 2);
        assertEquals("École", Itineraire.plusProche(durees, Set.of()), "Sans ville traitée, la plus proche est l'école (0 minute).");
        assertEquals("Mairie", Itineraire.plusProche(durees, Set.of("École")), "L'école traitée, la plus proche est la mairie (2 minutes).");
        assertNull(Itineraire.plusProche(durees, Set.of("École", "Gare", "Mairie")), "Toutes les villes traitées : null.");
    }

    @Test
    @DisplayName("durees : le plus rapide n'est pas toujours le plus direct")
    void durees() {
        Map<String, Integer> attendu = Map.of("École", 0, "Mairie", 2, "Gare", 5, "Lac", 9, "Forêt", 12, "Parc", 13);
        assertEquals(attendu, Itineraire.durees(ROUTES, "École"),
                "Depuis l'école : la gare en 5 min (par la mairie), le parc en 13 min ; le château est inatteignable et n'apparaît pas.");
        assertEquals(Map.of("Château", 0, "Parc", 2), Itineraire.durees(ROUTES, "Château"), "Depuis le château, seul le parc est atteignable.");
    }

    @Test
    @DisplayName("itineraire : les villes du trajet le plus rapide")
    void itineraire() {
        assertEquals(List.of("École", "Mairie", "Gare", "Forêt", "Parc"), Itineraire.itineraire(ROUTES, "École", "Parc"),
                "Le trajet le plus rapide vers le parc passe par la mairie, la gare et la forêt (13 minutes).");
        assertEquals(List.of("École"), Itineraire.itineraire(ROUTES, "École", "École"), "Si le départ est l'arrivée : [École].");
        assertEquals(List.of(), Itineraire.itineraire(ROUTES, "Parc", "École"), "Routes à sens unique : aucun trajet du parc vers l'école.");
    }

    @Test
    @DisplayName("dureeTotale : addition des routes, -1 si une route manque")
    void dureeTotale() {
        assertEquals(13, Itineraire.dureeTotale(ROUTES, List.of("École", "Mairie", "Gare", "Forêt", "Parc")), "École → Mairie → Gare → Forêt → Parc : 2 + 3 + 7 + 1 = 13 minutes.");
        assertEquals(15, Itineraire.dureeTotale(ROUTES, List.of("École", "Gare", "Lac", "Parc")), "École → Gare → Lac → Parc : 6 + 4 + 5 = 15 minutes.");
        assertEquals(-1, Itineraire.dureeTotale(ROUTES, List.of("École", "Parc")), "Il n'existe pas de route directe École → Parc : -1.");
        assertEquals(0, Itineraire.dureeTotale(ROUTES, List.of("École")), "Une seule ville : 0 minute.");
        assertEquals(0, Itineraire.dureeTotale(ROUTES, List.of()), "Aucune ville : 0 minute.");
    }
}
