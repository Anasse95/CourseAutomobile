import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public class Course {

    private enum Etat { CONFIGUREE, EN_COURS, TERMINEE }

    private String id;
    private String nom;
    private int distanceTotale;
    private int totalTours;
    private List<Participation> participants;
    private List<Participation> classement;
    private Etat etat;

    public Course(String id, String nom, int distanceTotale, List<Voiture> voitures) {
        this.id = Voiture.texteObligatoire(id, "id de la course");
        this.nom = Voiture.texteObligatoire(nom, "nom de la course");
        if (distanceTotale <= 0) {
            throw new IllegalArgumentException("La distance doit être positive.");
        }
        if (voitures == null || voitures.size() < 2) {
            throw new IllegalArgumentException("Au moins deux voitures sont requises.");
        }
        Set<String> vus = new HashSet<>();
        for (Voiture v : voitures) {
            if (v == null || !vus.add(v.getId())) {
                throw new IllegalArgumentException("Les voitures doivent être distinctes.");
            }
        }
        this.distanceTotale = distanceTotale;
        this.totalTours = 0;
        this.participants = new ArrayList<>();
        for (Voiture v : voitures) {
            this.participants.add(new Participation(v));
        }
        this.classement = new ArrayList<>();
        this.etat = Etat.CONFIGUREE;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public int getDistanceTotale() { return distanceTotale; }
    public int getTotalTours() { return totalTours; }
    public boolean estTerminee() { return etat == Etat.TERMINEE; }

    public List<Participation> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    public boolean contient(String idVoiture) {
        for (Participation p : participants) {
            if (p.getVoiture().getId().equals(idVoiture)) {
                return true;
            }
        }
        return false;
    }

    public void simuler(Consumer<String> sortie) {
        if (etat != Etat.CONFIGUREE) {
            throw new IllegalStateException("La course a déjà été lancée ou est terminée.");
        }
        etat = Etat.EN_COURS;
        while (resteDesParticipantsEnCourse()) {
            totalTours++;
            sortie.accept("--- Tour " + totalTours + " ---");
            for (Participation p : participants) {
                if (!p.estArrivee()) {
                    p.avancer(distanceTotale, totalTours);
                    String ligne = p.getVoiture().getId() + " : "
                            + p.getDistanceParcourue() + "/" + distanceTotale + " km";
                    if (p.estArrivee()) {
                        ligne += " (arrivée)";
                        classement.add(p);
                    }
                    sortie.accept(ligne);
                }
            }
        }
        classement.sort(Comparator
                .comparingInt(Participation::getTourArrivee)
                .thenComparingDouble(p -> (double) distanceTotale / p.getVoiture().getVitesse())
                .thenComparing(p -> p.getVoiture().getId()));
        etat = Etat.TERMINEE;
    }

    private boolean resteDesParticipantsEnCourse() {
        for (Participation p : participants) {
            if (!p.estArrivee()) {
                return true;
            }
        }
        return false;
    }

    public List<Participation> getClassement() {
        if (etat != Etat.TERMINEE) {
            throw new IllegalStateException("La course n'est pas terminée.");
        }
        return new ArrayList<>(classement);
    }
}