import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleCourse {
    private GestionCourses gestion;

    public ConsoleCourse() {
        this.gestion = new GestionCourses();
    }

    public static void main(String[] args) {
        ConsoleCourse app = new ConsoleCourse();
        if (args.length > 0 && "--auto".equals(args[0])) {
            app.simulationAutomatique();
        } else {
            Scanner scanner = new Scanner(System.in);
            app.menu(scanner);
        }
    }

    private String lire(Scanner c, String invite) {
        System.out.print(invite);
        return c.nextLine();
    }

    private int lireEntierPositif(Scanner c, String invite) {
        while (true) {
            try {
                String val = lire(c, invite).trim();
                int res = Integer.parseInt(val);
                if (res > 0) return res;
            } catch (NumberFormatException ignored) {}
            System.out.println("Veuillez saisir un entier positif.");
        }
    }

    private void menu(Scanner c) {
        while (true) {
            System.out.println();
            System.out.println("===== COURSE AUTOMOBILE =====");
            System.out.println("1. Ajouter une voiture");
            System.out.println("2. Lister les voitures");
            System.out.println("3. Rechercher une voiture");
            System.out.println("4. Modifier une voiture");
            System.out.println("5. Supprimer une voiture");
            System.out.println("6. Configurer une course");
            System.out.println("7. Démarrer la course");
            System.out.println("8. Consulter les résultats");
            System.out.println("9. Consulter la configuration");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            if (!c.hasNextLine()) {
                return;
            }
            String saisie = c.nextLine().trim();
            int choix;
            try {
                choix = Integer.parseInt(saisie);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un numéro du menu.");
                continue;
            }
            try {
                switch (choix) {
                    case 1: ajouterVoiture(c); break;
                    case 2: listerVoitures(); break;
                    case 3: rechercherVoiture(c); break;
                    case 4: modifierVoiture(c); break;
                    case 5: supprimerVoiture(c); break;
                    case 6: configurer(c); break;
                    case 7: demarrer(); break;
                    case 8: consulterResultats(); break;
                    case 9: consulterConfiguration(); break;
                    case 0:
                        System.out.println("Au revoir.");
                        return;
                    default:
                        System.out.println("Erreur : choix inconnu (0 à 9).");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private void ajouterVoiture(Scanner c) {
        String id = lire(c, "ID : ");
        String nom = lire(c, "Nom : ");
        String marque = lire(c, "Marque : ");
        int vitesse = lireEntierPositif(c, "Vitesse (km/tour) : ");
        gestion.ajouter(new Voiture(id, nom, marque, vitesse));
        System.out.println("Voiture ajoutée.");
    }

    private void listerVoitures() {
        List<Voiture> liste = gestion.lister();
        if (liste.isEmpty()) {
            System.out.println("Aucune voiture enregistrée.");
            return;
        }
        for (Voiture v : liste) {
            System.out.println(v);
        }
    }

    private void rechercherVoiture(Scanner c) {
        String id = lire(c, "ID : ").trim();
        Voiture v = gestion.rechercher(id);
        if (v == null) {
            System.out.println("Aucune voiture avec l'identifiant " + id + ".");
        } else {
            System.out.println(v);
        }
    }

    private void modifierVoiture(Scanner c) {
        String id = lire(c, "ID de la voiture à modifier : ").trim();
        String nom = lire(c, "Nouveau nom : ");
        String marque = lire(c, "Nouvelle marque : ");
        int vitesse = lireEntierPositif(c, "Nouvelle vitesse (km/tour) : ");
        gestion.modifier(id, nom, marque, vitesse);
        System.out.println("Voiture modifiée.");
    }

    private void supprimerVoiture(Scanner c) {
        String id = lire(c, "ID de la voiture à supprimer : ").trim();
        gestion.supprimer(id);
        System.out.println("Voiture supprimée.");
    }

    private void configurer(Scanner c) {
        if (gestion.lister().size() < 2) {
            System.out.println("Il faut au moins deux voitures dans le catalogue.");
            return;
        }
        String id = lire(c, "ID de course : ").trim();
        if (id.isEmpty()) {
            System.out.println("Erreur : l'identifiant de la course est obligatoire.");
            return;
        }
        String nom = lire(c, "Nom de course : ").trim();
        if (nom.isEmpty()) {
            System.out.println("Erreur : le nom de la course est obligatoire.");
            return;
        }
        int dist = lireEntierPositif(c, "Distance : ");

        listerVoitures();
        List<String> ids = new ArrayList<>();
        while (true) {
            String vid = lire(c, "ID d'une voiture à inscrire (ligne vide pour confirmer) : ").trim();
            if (vid.isEmpty()) {
                if (ids.size() >= 2) {
                    break;
                }
                System.out.println("Il faut au moins deux participants (" + ids.size() + " pour l'instant).");
                continue;
            }
            if (gestion.rechercher(vid) == null) {
                System.out.println("Voiture inconnue : " + vid);
            } else if (ids.contains(vid)) {
                System.out.println("Voiture déjà inscrite : " + vid);
            } else {
                ids.add(vid);
                System.out.println("Voiture inscrite : " + vid);
            }
        }
        Course course = gestion.configurer(id, nom, dist, ids);
        System.out.println("Course configurée.");
        afficherConfiguration(course);
    }

    private void afficherConfiguration(Course c) {
        System.out.println("Course : " + c.getId() + " - " + c.getNom()
                + " (" + c.getDistanceTotale() + " km)");
        System.out.println("Participants :");
        for (Participation p : c.getParticipants()) {
            System.out.println("  " + p.getVoiture());
        }
    }

    private void consulterConfiguration() {
        Course c = gestion.getCourseActuelle();
        if (c == null) {
            System.out.println("Aucune course configurée.");
        } else {
            afficherConfiguration(c);
        }
    }

    private void demarrer() {
        Course c = gestion.getCourseActuelle();
        if (c == null) throw new IllegalStateException("Aucune course configurée.");
        c.simuler(System.out::println);
        afficherResultats(c);
    }

    private void consulterResultats() {
        Course c = gestion.getCourseActuelle();
        if (c == null) {
            System.out.println("Aucune course configurée.");
        } else if (!c.estTerminee()) {
            System.out.println("Pas de résultats finaux pour la course actuelle.");
        } else {
            afficherResultats(c);
        }
    }

    private void afficherResultats(Course c) {
        List<Participation> classement = c.getClassement();
        System.out.println();
        System.out.println("===== CLASSEMENT =====");
        int rang = 1;
        for (Participation p : classement) {
            System.out.println(rang + ". " + p.getVoiture().getId() + " - " + p.getVoiture().getNom()
                    + " | tour d'arrivée : " + p.getTourArrivee()
                    + " | distance : " + p.getDistanceParcourue() + " km");
            rang++;
        }
        System.out.println("Gagnant : " + classement.get(0).getVoiture().getNom()
                + " (" + classement.get(0).getVoiture().getId() + ")");
        System.out.println("Total de tours : " + c.getTotalTours());
    }

    private void simulationAutomatique() {
        gestion = new GestionCourses();
        gestion.ajouter(new Voiture("V02", "Bolide", "Alpha", 55));
        gestion.ajouter(new Voiture("V03", "Foudre", "Beta", 60));
        gestion.ajouter(new Voiture("V01", "Eclair", "Gamma", 60));
        gestion.ajouter(new Voiture("V04", "Tortue", "Delta", 25));
        List<String> ids = new ArrayList<>();
        ids.add("V02");
        ids.add("V03");
        ids.add("V01");
        ids.add("V04");
        Course c = gestion.configurer("C1", "Course automatique", 100, ids);
        afficherConfiguration(c);
        System.out.println();
        demarrer();
    }
}