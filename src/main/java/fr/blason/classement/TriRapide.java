package fr.blason.classement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lot 2 « Le classement » : classer les scores du défi code avec le tri rapide (cours, chapitre 5).
 * Les méthodes renvoient de NOUVELLES listes et ne modifient jamais la liste reçue.
 * Interdit d'utiliser Collections.sort, List.sort ou les streams triés.
 */
public class TriRapide {

    /**
     * Valeurs de la liste inférieures OU ÉGALES au pivot, dans leur ordre d'origine.
     */
    public static List<Integer> petits(List<Integer> liste, int pivot) {
        List<Integer> resultat = new ArrayList<>();
        for (int valeur : liste) {
            if (valeur <= pivot) {
                resultat.add(valeur);
            }
        }
        return resultat;
    }

    /**
     * Valeurs de la liste strictement supérieures au pivot, dans leur ordre d'origine.
     * À COMPLÉTER.
     */
    public static List<Integer> grands(List<Integer> liste, int pivot) {
        List<Integer> resultat = new ArrayList<>();
        for (int valeur : liste) {
            if (valeur > pivot) {
                resultat.add(valeur);
            }
        }
        return resultat;
    }

    /**
     * Nouvelle liste triée par ordre croissant (tri rapide, pivot = premier élément).
     * À COMPLÉTER.
     */
    public static List<Integer> trier(List<Integer> liste) {
        if (liste.size() < 2) {                                   // cas de base
            return new ArrayList<>(liste);
        }

        int pivot = liste.get(0);
        List<Integer> reste = liste.subList(1, liste.size());     // tout sauf le pivot
        List<Integer> resultat = new ArrayList<>(trier(petits(reste, pivot)));
        resultat.add(pivot);
        resultat.addAll(trier(grands(reste, pivot)));
        return resultat;

    }

    /**
     * Tri des scores avec Collections.sort (ajouté par Kevin pendant la démo, « ça marche, non ? »).

    public static List<Integer> trierAvecCollections(List<Integer> scores) {
        List<Integer> copie = new ArrayList<>(scores);
        Collections.sort(copie);
        return copie;
    }
    */

    /**
     * Médiane des scores : la valeur du milieu de la liste triée ; avec un nombre pair de scores, la moyenne des
     * deux valeurs du milieu ; 0 si la liste est vide.
     * À COMPLÉTER.
     */
    public static double mediane(List<Integer> scores) {
        return 0;
    }

    /**
     * Les n meilleurs scores, du plus grand au plus petit (tous les scores s'il y en a moins de n).
     * À COMPLÉTER.
     */
    public static List<Integer> podium(List<Integer> scores, int n) {
        return new ArrayList<>();
    }
}
