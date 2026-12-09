public class VoitureRunnable implements Runnable {
    private final Voiture voiture;
    private final CourseConcurrente course;
    private final int delaiMs;
    private int distanceParcourue;

    public VoitureRunnable(Voiture voiture, CourseConcurrente course, int delaiMs) {
        this.voiture = voiture;
        this.course = course;
        this.delaiMs = delaiMs;
        this.distanceParcourue = 0;
    }

    @Override
    public void run() {
        int distanceTotale = course.getDistanceTotale();

        while (distanceParcourue < distanceTotale) {
            distanceParcourue = Math.min(

cat << 'EOF' > src/VoitureRunnable.java
public class VoitureRunnable implements Runnable {
    private final Voiture voiture;
    private final CourseConcurrente course;
    private final int delaiMs;
    private int distanceParcourue;

    public VoitureRunnable(Voiture voiture, CourseConcurrente course, int delaiMs) {
        this.voiture = voiture;
        this.course = course;
        this.delaiMs = delaiMs;
        this.distanceParcourue = 0;
    }

    @Override
    public void run() {
        int distanceTotale = course.getDistanceTotale();

        while (distanceParcourue < distanceTotale) {
            distanceParcourue = Math.min(
                distanceParcourue + voiture.getVitesse(),
                distanceTotale
            );

            System.out.println("[" + voiture.getNom() + "] " + distanceParcourue + " / " + distanceTotale + " km");

            if (distanceParcourue < distanceTotale) {
                try {
                    Thread.sleep(delaiMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Thread interrompu pour " + voiture.getNom());
                    return;
                }
            }
        }

        course.enregistrerArrivee(voiture);
    }
}
