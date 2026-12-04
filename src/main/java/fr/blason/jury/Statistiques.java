package fr.blason.jury;
/**
 * Lot 1 « Le jury » : statistiques des notes, pour les résultats annoncés par Delphine (cours, chapitre 0).public class Statistiques {
/**
     * Moyenne des notes ; 0 si le tableau est vide.public static double moyenne(double[] notes) {
        if (notes.length == 0) {
            return 0;
        }double somme = 0;
        for (int i = 0; i < notes.length; i++) {
            somme = somme + notes[i];return somme / notes.length;
    }/**
     * Plus haute note du tableau ; 0 si le tableau est vide.public static double meilleureNote(double[] notes) {
        double meilleure = 0;
        if (notes.length == 0) {
            return 0;
        }0];
        for (int i = 1; i < notes.length; i++) {
            if (notes[i] > meilleure) {
                meilleure = notes[i];return meilleure;
    }/**
     * Nombre de notes supérieures ou égales au seuil.public static int nombreAdmis(double[] notes, double seuil) {
        int compteur = 0;
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] >= seuil) {
                compteur++;return compteur;
    }/**
     * Nombre de notes comprises entre min et max (bornes incluses).public static int nombreDeNotesEntre(double[] notes, double min, double max) {
        int compteur = 0;
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] >= min && notes[i] <= max) {
                compteur++;return compteur;
    }/**
     * Moyenne avec un bonus de 2 points pour tout le monde (ajoutée par Kevin, « pour faire plaisir au jury »).public static double moyenneAvecBonus(double[] notes) {
        if (notes.length == 0) {
            return 0;
        }double somme = 0;
        for (int i = 0; i < notes.length; i++) {
            somme = 0;
            somme = somme + notes[i];return (somme / notes.length) + 2;
    }/**
     * Mention du jury : « Très bien » (16 et plus), « Bien » (14 et plus), « Assez bien » (12 et plus),public static String mention(double moyenne) {
        if (moyenne >= 16) {
            return "Très bien";
        } else if (moyenne >= 14) {
            return "Bien";
        } else if (moyenne >= 12) {
            return "Assez bien";
        } else if (moyenne >= 10) {
            return "Passable";
        } else {
            return "Ajourné";
        }
