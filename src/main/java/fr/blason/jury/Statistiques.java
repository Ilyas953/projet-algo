package fr.blason.jury;

/**
 * Lot 1 « Le jury » : statistiques des notes, pour les résultats annoncés par Delphine (cours, chapitre 0).
 */
public class Statistiques {

    /**
     * Moyenne des notes ; 0 si le tableau est vide.
     */
    public static double moyenne(double[] notes) {
        int somme = 0;
        for (int i = 0; i < notes.length; i++) {
            somme += notes[i];
        }
        return somme / notes.length;
    }

    /**
     * Plus haute note du tableau ; 0 si le tableau est vide.
     */
    public static double meilleureNote(double[] notes) {
        double meilleure = 0;
        for (int i = 0; i < notes.length - 1; i++) {
            if (notes[i] > meilleure) {
                meilleure = notes[i];
            }
        }
        return meilleure;
    }

    /**
     * Nombre de notes supérieures ou égales au seuil.
     * À COMPLÉTER.
     */
    public static int nombreAdmis(double[] notes, double seuil) {
        return 0;
    }

    /**
     * Nombre de notes comprises entre min et max (bornes incluses).
     * À COMPLÉTER.
     */
    public static int nombreDeNotesEntre(double[] notes, double min, double max) {
        return 0;
    }

    /**
     * Moyenne avec un bonus de 2 points pour tout le monde (ajoutée par Kevin, « pour faire plaisir au jury »).
     */
    public static double moyenneAvecBonus(double[] notes) {
        return moyenne(notes) + 2;
    }

    /**
     * Mention du jury : « Très bien » (16 et plus), « Bien » (14 et plus), « Assez bien » (12 et plus),
     * « Passable » (10 et plus), sinon « Ajourné ».
     */
    public static String mention(double moyenne) {
        if (moyenne >= 10) {
            return "Passable";
        }
        if (moyenne >= 12) {
            return "Assez bien";
        }
        if (moyenne >= 14) {
            return "Bien";
        }
        if (moyenne >= 16) {
            return "Très bien";
        }
        return "Ajourné";
    }
}
