import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class GestionCourses {
    private Map<String, Voiture> voitures;
    private Course courseActuelle;

    public GestionCourses() {
        this.voitures = new TreeMap<>();
    }

    public void ajouter(Voiture v) {
        if (v == null) {
            throw new IllegalArgumentException("La voiture est obligatoire.");
        }
        if (voitures.containsKey(v.getId())) {
            throw new IllegalArgumentException("ID déjà existant.");
        }
        voitures.put(v.getId(), v);
    }

    public List<Voiture> lister() {
        return new ArrayList<>(voitures.values());
    }

    public Voiture rechercher(String id) {
        return voitures.get(id);
    }

    private void verifierModifiable(String id) {
        if (courseActuelle != null && !courseActuelle.estTerminee()) {
            if (courseActuelle.contient(id)) {
                throw new IllegalStateException("Voiture engagée dans une course non terminée.");
            }
        }
    }

    public void modifier(String id, String nom, String marque, int vitesse) {
        verifierModifiable(id);
        Voiture v = rechercher(id);
        if (v == null) throw new IllegalArgumentException("Voiture introuvable.");
        voitures.put(id, new Voiture(id, nom, marque, vitesse));
    }

    public void supprimer(String id) {
        verifierModifiable(id);
        if (!voitures.containsKey(id)) throw new IllegalArgumentException("Voiture introuvable.");
        voitures.remove(id);
    }

    public Course configurer(String id, String nom, int distance, List<String> idsVoitures) {
        if (idsVoitures == null) {
            throw new IllegalArgumentException("Au moins deux voitures sont requises.");
        }
        List<Voiture> selection = new ArrayList<>();
        for (String vid : idsVoitures) {
            Voiture v = rechercher(vid);
            if (v == null) throw new IllegalArgumentException("Voiture inconnue : " + vid);
            selection.add(v);
        }
        // La course précédente n'est remplacée qu'après validation complète.
        Course nouvelle = new Course(id, nom, distance, selection);
        this.courseActuelle = nouvelle;
        return nouvelle;
    }

    public Course getCourseActuelle() {
        return courseActuelle;
    }
}