public class VoitureRunnable implements Runnable {
    private Voiture voiture;
    private CourseConcurrente course;
    private int delaiMs;

    public VoitureRunnable(Voiture voiture, CourseConcurrente course, int delaiMs) {
        this.voiture = voiture;
        this.course = course;
        this.delaiMs = delaiMs;
    }

    @Override
    public void run() {
        int distanceTotale = course.getDistanceTotale();

        while (voiture.getDistanceParcourue() < distanceTotale) {
            int nouvelleDistance = Math.min(
                voiture.getDistanceParcourue() + voiture.getVitesse(),
                distanceTotale
            );
            voiture.setDistanceParcourue(nouvelleDistance);

            System.out.println("[" + voiture.getNom() + "] " + nouvelleDistance + " / " + distanceTotale + " km");

            if (nouvelleDistance < distanceTotale) {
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
