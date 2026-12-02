package fr.blason.trajets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Lot 4 « Les trajets » : le trajet le plus rapide du car pour la sortie, avec l'algorithme de Dijkstra
 * (cours, chapitre 7). routes.get("École").get("Gare") vaut la durée en minutes de la route École → Gare.
 */
public class Itineraire {

    /**
     * Parmi les villes non traitées dont la durée est connue, celle qui a la PLUS PETITE durée ; null si aucune.
     */
    public static String plusProche(Map<String, Integer> durees, Set<String> traitees) {
        String meilleure = null;
        for (String ville : durees.keySet()) {
            if (!traitees.contains(ville) && (meilleure == null || durees.get(ville) > durees.get(meilleure))) {
                meilleure = ville;
            }
        }
        return meilleure;
    }

    /**
     * Durée minimale (en minutes) de depart à chaque ville atteignable, depart compris (0).
     * À COMPLÉTER.
     */
    public static Map<String, Integer> durees(Map<String, Map<String, Integer>> routes, String depart) {
        return new HashMap<>();
    }

    /**
     * Itinéraire « au hasard » : prend à chaque ville la première route venue (proposé par Kevin au chauffeur,
     * qui a refusé).
     */
    public static List<String> itineraireAuHasard(Map<String, Map<String, Integer>> routes, String depart, String arrivee) {
        List<String> trajet = new ArrayList<>();
        String ville = depart;
        trajet.add(ville);
        while (!ville.equals(arrivee) && !routes.getOrDefault(ville, Map.of()).isEmpty() && trajet.size() < 20) {
            ville = routes.get(ville).keySet().iterator().next();
            trajet.add(ville);
        }
        return trajet;
    }

    /**
     * Villes du trajet le plus rapide, de depart à arrivee compris ; liste vide si l'arrivée est inatteignable.
     * À COMPLÉTER.
     */
    public static List<String> itineraire(Map<String, Map<String, Integer>> routes, String depart, String arrivee) {
        return new ArrayList<>();
    }

    /**
     * Durée totale d'un trajet donné ville par ville ; -1 si une des routes n'existe pas ; 0 pour 0 ou 1 ville.
     * À COMPLÉTER.
     */
    public static int dureeTotale(Map<String, Map<String, Integer>> routes, List<String> villes) {
        return 0;
    }
}
