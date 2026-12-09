public class Voiture {
    private String id;
    private String nom;
    private String marque;
    private int vitesse;
    private int distanceParcourue;

    public Voiture(String id, String nom, String marque, int vitesse) {
        this.id = id;
        this.nom = nom;
        this.marque = marque;
        this.vitesse = vitesse;
        this.distanceParcourue = 0;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getMarque() { return marque; }
    public int getVitesse() { return vitesse; }
    public int getDistanceParcourue() { return distanceParcourue; }

    public void setDistanceParcourue(int distanceParcourue) {
        this.distanceParcourue = distanceParcourue;
    }

    public void reinitialiserDistance() {
        this.distanceParcourue = 0;
    }
}
