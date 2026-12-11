public class Participation {
    private Voiture voiture;
    private int distanceParcourue;
    private int tourArrivee;

    Participation(Voiture voiture) {
        this.voiture = voiture;
        this.distanceParcourue = 0;
        this.tourArrivee = 0;
    }

    void avancer(int d, int tour) {
        if (!estArrivee()) {
            this.distanceParcourue += voiture.getVitesse();
            if (this.distanceParcourue >= d) {
                this.distanceParcourue = d;
                this.tourArrivee = tour;
            }
        }
    }

    public Voiture getVoiture() { return voiture; }
    public int getDistanceParcourue() { return distanceParcourue; }
    public int getTourArrivee() { return tourArrivee; }

    public boolean estArrivee() {
        return tourArrivee > 0;
    }
}