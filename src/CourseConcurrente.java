import java.util.ArrayList;
import java.util.List;

public class CourseConcurrente {
    private String nomCourse;
    private int distanceTotale;
    private List<Voiture> classement;

    public CourseConcurrente(String nomCourse, int distanceTotale) {
        this.nomCourse = nomCourse;
        this.distanceTotale = distanceTotale;
        this.classement = new ArrayList<>();
    }

    public int getDistanceTotale() {
        return distanceTotale;
    }

    public synchronized void enregistrerArrivee(Voiture voiture) {
        if (!classement.contains(voiture)) {
            classement.add(voiture);
            System.out.println(voiture.getNom() + " franchit la ligne d'arrivee !");
        }
    }

    public synchronized List<Voiture> getClassement() {
        return new ArrayList<>(classement);
    }

    public void afficherClassement() {
        System.out.println("\nCLASSEMENT");
        for (int i = 0; i < classement.size(); i++) {
            Voiture v = classement.get(i);
            System.out.println((i + 1) + ". " + v.getNom() + " (ID: " + v.getId() + ", Vitesse: " + v.getVitesse() + " km/tour)");
        }
    }
}
