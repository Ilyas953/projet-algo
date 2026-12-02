package fr.blason.donnees;

import java.util.List;
import java.util.Map;

/**
 * Les données de la grande journée de fin d'année, préparées par Valérie.
 * NE PAS MODIFIER CE FICHIER : la console et les tests s'en servent.
 */
public final class DonneesEcole {

    private DonneesEcole() {
    }

    /** Noms des étudiants, dans le même ordre que NUMEROS et NOTES. */
    public static final String[] ETUDIANTS = {
            "Léa Martin", "Tom Bernard", "Inès Petit", "Hugo Robert", "Jade Richard", "Nolan Durand",
            "Sarah Dubois", "Yanis Moreau", "Chloé Laurent", "Adam Simon", "Manon Michel", "Lucas Lefebvre"
    };

    /** Numéros d'étudiant, triés par ordre croissant (indispensable pour la recherche binaire). */
    public static final int[] NUMEROS = {
            1003, 1008, 1015, 1021, 1042, 1057, 1063, 1078, 1091, 1099, 1104, 1120
    };

    /** Notes de chaque étudiant (une ligne par étudiant). */
    public static final double[][] NOTES = {
            {14, 16.5, 12, 15},
            {9, 11, 8.5, 10},
            {18, 17, 19.5, 16},
            {12, 10, 13, 11.5},
            {7, 9.5, 10, 8},
            {15, 13, 14, 16},
            {11, 12, 10.5, 13},
            {6, 8, 9, 7.5},
            {16, 15.5, 17, 14},
            {10, 10, 10, 10},
            {13.5, 14, 12, 15},
            {8, 12, 9, 11}
    };

    /** Effectifs des trois promotions qui participent au projet commun : développeurs, concepteurs, réseaux. */
    public static final int[] EFFECTIFS_PROMOTIONS = {24, 18, 30};

    /** Scores du défi code de l'après-midi (un score par équipe, dans l'ordre d'arrivée). */
    public static final List<Integer> SCORES_DEFI = List.of(
            420, 385, 512, 298, 512, 450, 377, 610, 245, 398, 450, 530, 301, 488, 275, 560);

    /** Plan de l'école pour les visiteurs : chaque salle et les salles voisines (une porte entre les deux). */
    public static final Map<String, List<String>> PLAN = Map.ofEntries(
            Map.entry("Accueil", List.of("Couloir A", "Cafétéria")),
            Map.entry("Couloir A", List.of("Accueil", "Salle 101", "Salle 102", "Escalier")),
            Map.entry("Cafétéria", List.of("Accueil", "Couloir B")),
            Map.entry("Couloir B", List.of("Cafétéria", "Salle 201", "Labo")),
            Map.entry("Salle 101", List.of("Couloir A")),
            Map.entry("Salle 102", List.of("Couloir A", "Labo")),
            Map.entry("Salle 201", List.of("Couloir B")),
            Map.entry("Labo", List.of("Couloir B", "Salle 102", "Salle serveur")),
            Map.entry("Salle serveur", List.of("Labo")),
            Map.entry("Escalier", List.of("Couloir A", "Amphithéâtre")),
            Map.entry("Amphithéâtre", List.of("Escalier")),
            Map.entry("Local technique", List.of()));

    /** Routes de la sortie en car : durée en minutes, routes à sens unique (le car ne fait que l'aller). */
    public static final Map<String, Map<String, Integer>> ROUTES = Map.of(
            "École", Map.of("Gare", 6, "Mairie", 2),
            "Mairie", Map.of("Gare", 3, "Lac", 9),
            "Gare", Map.of("Lac", 4, "Forêt", 7),
            "Lac", Map.of("Parc", 5),
            "Forêt", Map.of("Parc", 1),
            "Parc", Map.of(),
            "Château", Map.of("Parc", 2));
}
