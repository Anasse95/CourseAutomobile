public class Voiture {
    private String id;
    private String nom;
    private String marque;
    private int vitesse;

    public Voiture(String id, String nom, String marque, int vitesse) {
        this.id = texteObligatoire(id, "id");
        this.nom = texteObligatoire(nom, "nom");
        this.marque = texteObligatoire(marque, "marque");
        if (vitesse <= 0) {
            throw new IllegalArgumentException("La vitesse doit être positive.");
        }
        this.vitesse = vitesse;
    }

    static String texteObligatoire(String v, String c) {
        if (v == null || v.trim().isEmpty()) {
            throw new IllegalArgumentException("Le champ " + c + " est obligatoire.");
        }
        return v.trim();
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getMarque() { return marque; }
    public int getVitesse() { return vitesse; }

    @Override
    public String toString() {
        return id + " - " + nom + " (" + marque + ") : " + vitesse + " km/tour";
    }
}erreur volontaire
