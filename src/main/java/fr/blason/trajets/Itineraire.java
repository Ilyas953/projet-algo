package fr.blason.trajets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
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
     * IMPACT EQUIPE : Ilyas — comparaison corrigée (« < » au lieu de « > ») pour garder la plus petite durée.
     */
    public static String plusProche(Map<String, Integer> durees, Set<String> traitees) {
        String meilleure = null;
        for (String ville : durees.keySet()) {
            if (!traitees.contains(ville) && (meilleure == null || durees.get(ville) < durees.get(meilleure))) {
                meilleure = ville;
            }
        }
        return meilleure;
    }

    /**
     * Durée minimale (en minutes) de depart à chaque ville atteignable, depart compris (0).
     * IMPACT EQUIPE : Ilyas — algorithme de Dijkstra : on traite la ville la plus proche et on met à jour ses voisines.
     */
    public static Map<String, Integer> durees(Map<String, Map<String, Integer>> routes, String depart) {
        Map<String, Integer> durees = new HashMap<>();
        durees.put(depart, 0);
        Set<String> traitees = new HashSet<>();

        String ville = plusProche(durees, traitees);
        while (ville != null) {
            for (String voisine : routes.getOrDefault(ville, Map.of()).keySet()) {
                int nouvelle = durees.get(ville) + routes.get(ville).get(voisine);
                if (!durees.containsKey(voisine) || nouvelle < durees.get(voisine)) {
                    durees.put(voisine, nouvelle);
                }
            }
            traitees.add(ville);
            ville = plusProche(durees, traitees);
        }
        return durees;
    }

    /**
     * Villes du trajet le plus rapide, de depart à arrivee compris ; liste vide si l'arrivée est inatteignable.
     * IMPACT EQUIPE : Ilyas — Dijkstra en retenant la ville précédente, puis on remonte de l'arrivée au départ.
     */
    public static List<String> itineraire(Map<String, Map<String, Integer>> routes, String depart, String arrivee) {
        Map<String, Integer> durees = new HashMap<>();
        durees.put(depart, 0);
        Map<String, String> parents = new HashMap<>();
        Set<String> traitees = new HashSet<>();

        String ville = plusProche(durees, traitees);
        while (ville != null) {
            for (String voisine : routes.getOrDefault(ville, Map.of()).keySet()) {
                int nouvelle = durees.get(ville) + routes.get(ville).get(voisine);
                if (!durees.containsKey(voisine) || nouvelle < durees.get(voisine)) {
                    durees.put(voisine, nouvelle);
                    parents.put(voisine, ville);
                }
            }
            traitees.add(ville);
            ville = plusProche(durees, traitees);
        }

        if (!durees.containsKey(arrivee)) {
            return new ArrayList<>();
        }

        List<String> chemin = new ArrayList<>();
        String etape = arrivee;
        while (etape != null) {
            chemin.add(0, etape);
            etape = parents.get(etape);
        }
        return chemin;
    }

    /**
     * Durée totale d'un trajet donné ville par ville ; -1 si une des routes n'existe pas ; 0 pour 0 ou 1 ville.
     * IMPACT EQUIPE : Ilyas — addition des routes successives, -1 dès qu'une route manque.
     */
    public static int dureeTotale(Map<String, Map<String, Integer>> routes, List<String> villes) {
        int total = 0;
        for (int i = 0; i + 1 < villes.size(); i++) {
            Integer duree = routes.getOrDefault(villes.get(i), Map.of()).get(villes.get(i + 1));
            if (duree == null) {
                return -1;
            }
            total += duree;
        }
        return total;
    }
}
