import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import static org.junit.jupiter.api.Assertions.*;

public class TestCourse {

    @Test
    void testCreation() {
        Voiture v1 = new Voiture("V1", "Eclair", "Rouge", 100);
        Voiture v2 = new Voiture("V2", "Tonnerre", "Bleu", 80);
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(v1);
        voitures.add(v2);

        Course c = new Course("C1", "Grand Prix", 500, voitures);
        
        assertEquals("C1", c.getId());
        assertEquals(2, c.getParticipants().size());
        assertFalse(c.estTerminee());
    }

    @Test
    void testValidation() {
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(new Voiture("V1", "Test", "Noir", 50));

        assertThrows(IllegalArgumentException.class, () -> {
            new Course("C_ERR", "Erreur", -10, voitures);
        });
    }

    @Test
    void testProgressionEtArrivee() {
        Voiture v1 = new Voiture("V1", "Fusée", "Vert", 100);
        Voiture v2 = new Voiture("V2", "Comète", "Blanc", 80);
        List<Voiture> voitures = new ArrayList<>();
        voitures.add(v1);
        voitures.add(v2);

        Course c = new Course("C2", "Sprint", 100, voitures);
        c.simuler(System.out::println);

        assertTrue(c.estTerminee());
        assertTrue(c.getClassement().get(0).getDistanceParcourue() >= 100);
    }

    @Test
    void testClassementEtDepartage() {
        Voiture v1 = new Voiture("V1", "Lente", "Jaune", 10);
        Voiture v2 = new Voiture("V2", "Rapide", "Or", 10);

        Participation p1 = new Participation(v1);
        p1.avancer(10, 5);

        Participation p2 = new Participation(v2);
        p2.avancer(10, 2);

        List<Participation> classement = new ArrayList<>();
        classement.add(p1);
        classement.add(p2);

        Collections.sort(classement, new Comparator<Participation>() {
            @Override
            public int compare(Participation a, Participation b) {
                int cmpDist = Integer.compare(b.getDistanceParcourue(), a.getDistanceParcourue());
                if (cmpDist != 0) {
                    return cmpDist;
                }
                return Integer.compare(a.getTourArrivee(), b.getTourArrivee());
            }
        });

        assertEquals("V2", classement.get(0).getVoiture().getId());
        assertEquals("V1", classement.get(1).getVoiture().getId());
    }
}