import java.util.ArrayList;
import java.util.List;

public class TestCourse {

    private static int reussis = 0;
    private static int echoues = 0;

    public static void main(String[] args) {
        lancer("Création d'une voiture et d'une course", TestCourse::testCreation);
        lancer("Progression d'une voiture", TestCourse::testProgression);
        lancer("Détection de l'arrivée", TestCourse::testArrivee);
        lancer("Validation des données", TestCourse::testValidation);
        lancer("Cohérence du classement et départage", TestCourse::testClassementEtDepartage);

        System.out.println();
        System.out.println("Tests réussis : " + reussis + " / " + (reussis + echoues));
        if (echoues > 0) {
            System.out.println("Echec : " + echoues + " test(s) en erreur.");
            System.exit(1);
        }
        System.out.println("Tous les tests sont passés.");
    }

    static void testCreation() {
        Voiture v1 = new Voiture("V1", "Eclair", "Rouge", 100);
        Voiture v2 = new Voiture("V2", "Tonnerre", "Bleu", 80);
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(v1);
        voitures.add(v2);

        assertEquals("V1", v1.getId());
        assertEquals("Eclair", v1.getNom());
        assertEquals("Rouge", v1.getMarque());
        assertEquals(100, v1.getVitesse());

        Course c = new Course("C1", "Grand Prix", 500, voitures);

        assertEquals("C1", c.getId());
        assertEquals(2, c.getParticipants().size());
        assertFalse(c.estTerminee());
    }

    static void testProgression() {
        Participation p = new Participation(new Voiture("V1", "Fusée", "Vert", 30));

        assertEquals(0, p.getDistanceParcourue());
        p.avancer(100, 1);
        assertEquals(30, p.getDistanceParcourue());
        p.avancer(100, 2);
        p.avancer(100, 3);
        assertEquals(90, p.getDistanceParcourue());
        p.avancer(100, 4);
        assertEquals(100, p.getDistanceParcourue());
        p.avancer(100, 5);
        assertEquals(100, p.getDistanceParcourue());
    }

    static void testArrivee() {
        Voiture v1 = new Voiture("V1", "Fusée", "Vert", 100);
        Voiture v2 = new Voiture("V2", "Comète", "Blanc", 80);
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(v1);
        voitures.add(v2);

        Course c = new Course("C2", "Sprint", 100, voitures);
        c.simuler(ligne -> { });

        assertTrue(c.estTerminee());
        for (Participation p : c.getParticipants()) {
            assertTrue(p.estArrivee());
            assertEquals(100, p.getDistanceParcourue());
        }
        assertEquals(1, c.getClassement().get(0).getTourArrivee());
        assertEquals(2, c.getClassement().get(1).getTourArrivee());
        assertEquals(2, c.getTotalTours());
    }

    static void testValidation() {
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(new Voiture("V1", "Test", "Noir", 50));
        voitures.add(new Voiture("V2", "Test2", "Gris", 40));

        assertThrows(() -> new Voiture("V3", "Erreur", "Rouge", 0));
        assertThrows(() -> new Course("C_ERR", "Erreur", -10, voitures));
        assertThrows(() -> new Course("C_ERR", "Erreur", 100, voitures.subList(0, 1)));

        GestionCourses g = new GestionCourses();
        g.ajouter(voitures.get(0));
        assertThrows(() -> g.ajouter(new Voiture("V1", "Doublon", "Blanc", 60)));
    }

    static void testClassementEtDepartage() {
        // Jeu du mode automatique : V01 et V03 (60 km/tour) et V02 (55 km/tour) arrivent au tour 2.
        // Départage : temps théorique (100 / vitesse), puis identifiant.
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(new Voiture("V02", "Bolide", "Alpha", 55));
        voitures.add(new Voiture("V03", "Foudre", "Beta", 60));
        voitures.add(new Voiture("V01", "Eclair", "Gamma", 60));
        voitures.add(new Voiture("V04", "Tortue", "Delta", 25));

        Course c = new Course("C3", "Course automatique", 100, voitures);
        c.simuler(ligne -> { });
        List<Participation> classement = c.getClassement();

        assertEquals("V01", classement.get(0).getVoiture().getId());
        assertEquals("V03", classement.get(1).getVoiture().getId());
        assertEquals("V02", classement.get(2).getVoiture().getId());
        assertEquals("V04", classement.get(3).getVoiture().getId());
        assertEquals(4, c.getTotalTours());
    }

    private static void lancer(String nom, Runnable test) {
        try {
            test.run();
            reussis++;
            System.out.println("[OK] " + nom);
        } catch (Throwable e) {
            echoues++;
            System.out.println("[ECHEC] " + nom + " : " + e.getMessage());
        }
    }

    private static void assertEquals(Object attendu, Object obtenu) {
        if (!attendu.equals(obtenu)) {
            throw new AssertionError(attendu + " attendu, " + obtenu + " obtenu");
        }
    }

    private static void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("condition vraie attendue");
        }
    }

    private static void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("condition fausse attendue");
        }
    }

    private static void assertThrows(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return;
        }
        throw new AssertionError("une exception était attendue");
    }
}