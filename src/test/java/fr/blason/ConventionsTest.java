package fr.blason;

import fr.blason.classement.TriRapide;
import fr.blason.classement.TriSelection;
import fr.blason.groupes.Groupes;
import fr.blason.groupes.Recursivite;
import fr.blason.jury.Recherche;
import fr.blason.jury.Statistiques;
import fr.blason.trajets.Itineraire;
import fr.blason.trajets.PlanEcole;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Règles de l'équipe — NE PAS MODIFIER. Vérifie le ménage du code (méthodes parasites supprimées), les algorithmes
 * écrits à la main, et le tag « IMPACT EQUIPE » sur chaque méthode que l'équipe a modifiée ou complétée.
 */
@DisplayName("Règles de l'équipe")
class ConventionsTest {

    private static final String RACINE = "src/main/java/fr/blason/";

    /** Méthodes parasites, ajoutées par erreur (ou par Kevin…) : elles doivent disparaître du projet. */
    private static final Map<Class<?>, String> PARASITES = Map.of(
            Statistiques.class, "moyenneAvecBonus",
            Recherche.class, "rechercheAuHasard",
            TriSelection.class, "trierAvecJava",
            TriRapide.class, "trierAvecCollections",
            Groupes.class, "pgcdLent",
            Recursivite.class, "sommeAvecBoucle",
            PlanEcole.class, "parcoursEnProfondeur",
            Itineraire.class, "itineraireAuHasard");

    /** Méthodes que l'équipe doit corriger ou compléter : chacune porte le tag « IMPACT EQUIPE : <prénom> … ». */
    private static final Map<String, List<String>> METHODES_IMPACTEES = Map.of(
            "jury/Statistiques.java", List.of("moyenne", "meilleureNote", "nombreAdmis", "nombreDeNotesEntre", "mention"),
            "jury/Recherche.java", List.of("rechercheBinaire", "nombreEssais"),
            "classement/TriSelection.java", List.of("indiceDuMinimum", "echanger", "trierCroissant", "classementDecroissant"),
            "classement/TriRapide.java", List.of("petits", "grands", "trier", "mediane", "podium"),
            "groupes/Groupes.java", List.of("pgcd", "tailleDesGroupes", "nombreDeGroupes", "ppcm"),
            "groupes/Recursivite.java", List.of("somme", "puissance", "maximum", "compterOccurrences"),
            "trajets/PlanEcole.java", List.of("existeChemin", "distance", "chemin", "nombreDeSallesProches"),
            "trajets/Itineraire.java", List.of("plusProche", "durees", "itineraire", "dureeTotale"));

    private static final Pattern TAG = Pattern.compile("IMPACT EQUIPE\\s*:\\s*\\S+");
    private static final Pattern BOUCLE = Pattern.compile("\\b(for|while)\\s*\\(");

    @TestFactory
    @DisplayName("Méthodes parasites supprimées")
    List<DynamicTest> parasitesSupprimes() {
        List<DynamicTest> tests = new ArrayList<>();
        PARASITES.forEach((classe, methode) -> tests.add(DynamicTest.dynamicTest(classe.getSimpleName() + "." + methode, () -> {
            boolean presente = Arrays.stream(classe.getDeclaredMethods()).anyMatch(m -> m.getName().equals(methode));
            assertFalse(presente, classe.getSimpleName() + "." + methode + " est une méthode parasite : la console ne s'en sert pas "
                    + "et elle ne respecte pas les règles du projet. Supprimez-la (et notez-le dans votre message de commit).");
        })));
        return tests;
    }

    @Test
    @DisplayName("Tris écrits à la main (aucun tri tout fait de Java)")
    void trisEcritsALaMain() throws IOException {
        for (String fichier : List.of("classement/TriSelection.java", "classement/TriRapide.java")) {
            String code = sansCommentaires(lire(fichier));
            for (String interdit : List.of("Arrays.sort", "Collections.sort", ".sort(", "sorted(")) {
                assertFalse(code.contains(interdit), fichier + " utilise « " + interdit + " » : le tri doit être écrit à la main.");
            }
        }
    }

    @Test
    @DisplayName("Recursivite.java : aucune boucle")
    void recursiviteSansBoucle() throws IOException {
        assertFalse(BOUCLE.matcher(sansCommentaires(lire("groupes/Recursivite.java"))).find(),
                "Recursivite.java contient une boucle (for ou while) : chaque méthode doit s'appeler elle-même.");
    }

    @Test
    @DisplayName("Groupes.pgcd : version récursive d'Euclide")
    void pgcdRecursif() throws IOException {
        String corps = corpsDeLaMethode(sansCommentaires(lire("groupes/Groupes.java")), "pgcd");
        assertFalse(BOUCLE.matcher(corps).find(), "pgcd ne doit contenir aucune boucle : utilisez la version récursive d'Euclide.");
        assertTrue(corps.contains("pgcd("), "pgcd doit s'appeler elle-même : pgcd(b, a % b).");
    }

    @TestFactory
    @DisplayName("Tag « IMPACT EQUIPE » sur chaque méthode traitée")
    List<DynamicTest> tagImpactEquipe() {
        List<DynamicTest> tests = new ArrayList<>();
        METHODES_IMPACTEES.forEach((fichier, methodes) -> {
            for (String methode : methodes) {
                tests.add(DynamicTest.dynamicTest(fichier + " · " + methode, () -> {
                    String commentaire = commentaireAuDessus(lire(fichier), methode);
                    assertTrue(TAG.matcher(commentaire).find(), "La méthode " + methode + " de " + fichier
                            + " doit porter, dans son commentaire, le tag « IMPACT EQUIPE : <prénom> — <ce que vous avez fait> ».");
                }));
            }
        });
        return tests;
    }

    private static String lire(String fichier) throws IOException {
        return Files.readString(Path.of(RACINE + fichier), StandardCharsets.UTF_8);
    }

    private static String sansCommentaires(String code) {
        return code.replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
    }

    /** Ligne de déclaration de la méthode (public static … nom(). */
    private static int ligneDeDeclaration(String[] lignes, String methode) {
        Pattern declaration = Pattern.compile("^\\s*(public|private|protected)?\\s*static\\s+[\\w<>\\[\\],\\s]+\\s" + methode + "\\s*\\(");
        for (int i = 0; i < lignes.length; i++) {
            if (declaration.matcher(lignes[i]).find()) {
                return i;
            }
        }
        return -1;
    }

    /** Commentaire placé juste au-dessus de la déclaration de la méthode. */
    private static String commentaireAuDessus(String code, String methode) {
        String[] lignes = code.split("\\R");
        int declaration = ligneDeDeclaration(lignes, methode);
        if (declaration < 0) {
            fail("La méthode " + methode + " est introuvable : ne la renommez pas et ne la supprimez pas.");
        }
        StringBuilder commentaire = new StringBuilder();
        for (int i = declaration - 1; i >= 0; i--) {
            String ligne = lignes[i].trim();
            boolean partieDuCommentaire = ligne.startsWith("*") || ligne.startsWith("/*") || ligne.startsWith("//")
                    || ligne.startsWith("@") || ligne.endsWith("*/");
            if (!partieDuCommentaire) {
                break;
            }
            commentaire.insert(0, ligne + "\n");
        }
        return commentaire.toString();
    }

    /** Corps de la méthode, des accolades ouvrante à fermante. */
    private static String corpsDeLaMethode(String code, String methode) {
        String[] lignes = code.split("\\R");
        int declaration = ligneDeDeclaration(lignes, methode);
        if (declaration < 0) {
            fail("La méthode " + methode + " est introuvable : ne la renommez pas et ne la supprimez pas.");
        }
        String suite = String.join("\n", Arrays.copyOfRange(lignes, declaration, lignes.length));
        int ouverture = suite.indexOf('{');
        int profondeur = 0;
        for (int i = ouverture; i < suite.length(); i++) {
            if (suite.charAt(i) == '{') {
                profondeur++;
            } else if (suite.charAt(i) == '}') {
                profondeur--;
                if (profondeur == 0) {
                    return suite.substring(ouverture, i + 1);
                }
            }
        }
        return suite.substring(ouverture);
    }
}
