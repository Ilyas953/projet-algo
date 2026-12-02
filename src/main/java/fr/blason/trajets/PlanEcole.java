package fr.blason.trajets;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
     */
    public static boolean existeChemin(Map<String, List<String>> plan, String depart, String arrivee) {
        if (depart.equals(arrivee)) {
            return true;
        }
        return voisines(plan, depart).contains(arrivee);
    }

    /**
     * Nombre minimal de portes à franchir de depart à arrivee ; -1 s'il n'existe aucun chemin.
     * À COMPLÉTER.
     */
    public static int distance(Map<String, List<String>> plan, String depart, String arrivee) {
        return -1;
    }

    /**
     * Parcours « en profondeur » : fonce le plus loin possible dans une direction avant de revenir (essai de Kevin
     * pour le plan, mais il ne donne pas le chemin le plus court).
     */
    public static Set<String> parcoursEnProfondeur(Map<String, List<String>> plan, String salle, Set<String> visitees) {
        visitees.add(salle);
        for (String voisine : voisines(plan, salle)) {
            if (!visitees.contains(voisine)) {
                parcoursEnProfondeur(plan, voisine, visitees);
            }
        }
        return new HashSet<>(visitees);
    }

    /**
     * Salles traversées par le chemin le plus court, de depart à arrivee compris ; liste vide si aucun chemin.
     * À COMPLÉTER.
     */
    public static List<String> chemin(Map<String, List<String>> plan, String depart, String arrivee) {
        return new ArrayList<>();
    }

    /**
     * Nombre de salles (le départ non compris) que l'on atteint en franchissant au plus maxPortes portes.
     * À COMPLÉTER.
     */
    public static int nombreDeSallesProches(Map<String, List<String>> plan, String depart, int maxPortes) {
        return 0;
    }
}
