package fr.blason.jury;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Lot 1 « Le jury » — NE PAS MODIFIER : ces tests décrivent ce que vos méthodes doivent faire. */
@DisplayName("Lot 1 · Statistiques des notes")
class StatistiquesTest {

    private static final double PRECISION = 0.0001;

    @Test
    @DisplayName("moyenne : notes à virgule, une seule note, tableau vide")
    void moyenne() {
        assertEquals(14.375, Statistiques.moyenne(new double[] {14, 16.5, 12, 15}), PRECISION,
                "La moyenne de {14, 16.5, 12, 15} vaut 14.375 : les parties décimales ne doivent pas être perdues.");
        assertEquals(7, Statistiques.moyenne(new double[] {7}), PRECISION, "La moyenne d'une seule note est cette note.");
        assertEquals(0, Statistiques.moyenne(new double[0]), PRECISION, "Un tableau vide donne 0 (sans division par zéro).");
    }

    @Test
    @DisplayName("meilleureNote : la dernière note compte aussi")
    void meilleureNote() {
        assertEquals(19.5, Statistiques.meilleureNote(new double[] {18, 17, 19.5, 16}), PRECISION, "La meilleure note de {18, 17, 19.5, 16} est 19.5.");
        assertEquals(17, Statistiques.meilleureNote(new double[] {14, 12, 17}), PRECISION, "Quand la meilleure note est la DERNIÈRE, elle doit être trouvée.");
        assertEquals(4, Statistiques.meilleureNote(new double[] {4, 3, 2}), PRECISION, "Quand la meilleure note est la première, elle doit être trouvée.");
        assertEquals(0, Statistiques.meilleureNote(new double[0]), PRECISION, "Un tableau vide donne 0.");
    }

    @Test
    @DisplayName("nombreAdmis : le seuil est compris")
    void nombreAdmis() {
        double[] notes = {12.5, 8, 15, 9.5, 17, 10};
        assertEquals(4, Statistiques.nombreAdmis(notes, 10), "Avec le seuil 10, il y a 4 admis (10 tout juste est admis).");
        assertEquals(2, Statistiques.nombreAdmis(notes, 15), "Avec le seuil 15, il y a 2 admis.");
        assertEquals(0, Statistiques.nombreAdmis(new double[0], 10), "Aucune note : aucun admis.");
    }

    @Test
    @DisplayName("nombreDeNotesEntre : bornes incluses")
    void nombreDeNotesEntre() {
        double[] notes = {12.5, 8, 15, 9.5, 17, 10, 12};
        assertEquals(3, Statistiques.nombreDeNotesEntre(notes, 10, 12.5), "Entre 10 et 12.5 (bornes comprises) : 12.5, 10 et 12.");
        assertEquals(0, Statistiques.nombreDeNotesEntre(notes, 18, 20), "Aucune note entre 18 et 20.");
        assertEquals(7, Statistiques.nombreDeNotesEntre(notes, 0, 20), "Toutes les notes sont entre 0 et 20.");
    }

    @Test
    @DisplayName("mention : chaque palier, et ses limites")
    void mention() {
        assertEquals("Très bien", Statistiques.mention(16), "16 donne « Très bien ».");
        assertEquals("Très bien", Statistiques.mention(18.25), "18.25 donne « Très bien ».");
        assertEquals("Bien", Statistiques.mention(14), "14 donne « Bien ».");
        assertEquals("Bien", Statistiques.mention(15.99), "15.99 donne « Bien ».");
        assertEquals("Assez bien", Statistiques.mention(12), "12 donne « Assez bien ».");
        assertEquals("Passable", Statistiques.mention(10), "10 donne « Passable ».");
        assertEquals("Ajourné", Statistiques.mention(9.99), "9.99 donne « Ajourné ».");
    }
}
