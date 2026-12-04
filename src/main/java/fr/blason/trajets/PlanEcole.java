package fr.blason.trajets;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Lot 4 « Les trajets » : guider les visiteurs dans l'école avec le parcours en largeur (cours, chapitre 6).
 * Le plan est un graphe : pour chaque salle, la liste des salles voisines (une porte entre les deux).
 */
public class PlanEcole {

    /** Salles voisines d'une salle ; liste vide si la salle n'est pas dans le plan (fourni). */
    public static List<String> voisines(Map<String, List<String>> plan, String salle) {
        return plan.getOrDefault(salle, List.of());
    }

    /**
     * Existe-t-il un chemin de depart à arrivee, en passant par autant de salles que nécessaire ?
     * IMPACT EQUIPE : Ilyas — parcours en largeur complet au lieu de regarder seulement les voisines directes.
     */
    public static boolean existeChemin(Map<String, List<String>> plan, String depart, String arrivee) {
        Queue<String> file = new ArrayDeque<>();
        file.add(depart);
        Set<String> visitees = new HashSet<>();
        visitees.add(depart);

        while (!file.isEmpty()) {
            String salle = file.poll();

            if (salle.equals(arrivee)) {
                return true;
            }

            for (String voisine : voisines(plan, salle)) {
                if (!visitees.contains(voisine)) {
                    visitees.add(voisine);
                    file.add(voisine);
                }
            }
        }
        return false;
    }

    /**
     * Nombre minimal de portes à franchir de depart à arrivee ; -1 s'il n'existe aucun chemin.
     * IMPACT EQUIPE : Ilyas — parcours en largeur, la distance de chaque salle est celle de sa parente + 1.
     */
    public static int distance(Map<String, List<String>> plan, String depart, String arrivee) {
        Queue<String> file = new ArrayDeque<>();
        file.add(depart);
        Map<String, Integer> distances = new HashMap<>();
        distances.put(depart, 0);

        while (!file.isEmpty()) {
            String salle = file.poll();

            if (salle.equals(arrivee)) {
                return distances.get(salle);
            }

            for (String voisine : voisines(plan, salle)) {
                if (!distances.containsKey(voisine)) {
                    distances.put(voisine, distances.get(salle) + 1);
                    file.add(voisine);
                }
            }
        }
        return -1;
    }

    /**
     * Salles traversées par le chemin le plus court, de depart à arrivee compris ; liste vide si aucun chemin.
     * IMPACT EQUIPE : Ilyas — parcours en largeur qui retient la salle d'où l'on vient, puis remonte depuis l'arrivée.
     */
    public static List<String> chemin(Map<String, List<String>> plan, String depart, String arrivee) {
        Queue<String> file = new ArrayDeque<>();
        file.add(depart);
        Set<String> visitees = new HashSet<>();
        visitees.add(depart);
        Map<String, String> parents = new HashMap<>();

        while (!file.isEmpty()) {
            String salle = file.poll();

            if (salle.equals(arrivee)) {
                break;
            }

            for (String voisine : voisines(plan, salle)) {
                if (!visitees.contains(voisine)) {
                    visitees.add(voisine);
                    parents.put(voisine, salle);
                    file.add(voisine);
                }
            }
        }

        if (!visitees.contains(arrivee)) {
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
     * Nombre de salles (le départ non compris) que l'on atteint en franchissant au plus maxPortes portes.
     * IMPACT EQUIPE : Ilyas — parcours en largeur, on compte les salles à maxPortes portes ou moins.
     */
    public static int nombreDeSallesProches(Map<String, List<String>> plan, String depart, int maxPortes) {
        Queue<String> file = new ArrayDeque<>();
        file.add(depart);
        Map<String, Integer> distances = new HashMap<>();
        distances.put(depart, 0);
        int nombre = 0;

        while (!file.isEmpty()) {
            String salle = file.poll();

            for (String voisine : voisines(plan, salle)) {
                if (!distances.containsKey(voisine)) {
                    distances.put(voisine, distances.get(salle) + 1);
                    if (distances.get(voisine) <= maxPortes) {
                        nombre++;
                        file.add(voisine);
                    }
                }
            }
        }
        return nombre;
    }
}
