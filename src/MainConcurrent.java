import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainConcurrent {

    public static void main(String[] args) {
        List<Voiture> voitures1 = Arrays.asList(
            new Voiture("V1", "Ferrari", "Ferrari", 20),
            new Voiture("V2", "BMW", "BMW", 15),
            new Voiture("V3", "Renault", "Renault", 10)
        );
        lancerCourseThreadsClassiques("Grand Prix - Threads Classiques", 100, voitures1);

        List<Voiture> voituresEgales = Arrays.asList(
            new Voiture("V1", "Ferrari-A", "Ferrari", 20),
            new Voiture("V2", "Ferrari-B", "Ferrari", 20)
        );
        lancerCourseThreadsClassiques("Test Vitesse Egale", 100, voituresEgales);

        List<Voiture> dixVoitures = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            dixVoitures.add(new Voiture("V" + i, "Voiture-" + i, "Marque", i * 5));
        }
        lancerCoursePoolThreads("Grand Prix - Pool de 3 Threads", 100, dixVoitures);
    }

    public static void lancerCourseThreadsClassiques(String nom, int distance, List<Voiture> participants) {
        System.out.println("\n==========================================");
        System.out.println("COURSE CONCURRENTE : " + nom);
        System.out.println("Distance : " + distance + " km");
        System.out.println("==========================================");

        CourseConcurrente course = new CourseConcurrente(nom, distance);
        List<Thread> threads = new ArrayList<>();

        for (Voiture v : participants) {
            v.reinitialiserDistance();
            Thread t = new Thread(new VoitureRunnable(v, course, 500));
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Attente interrompue : " + e.getMessage());
            }
        }

        course.afficherClassement();
    }

    public static void lancerCoursePoolThreads(String nom, int distance, List<Voiture> participants) {
        System.out.println("\n==========================================");
        System.out.println("COURSE POOL (3 THREADS) : " + nom);
        System.out.println("Distance : " + distance + " km");
        System.out.println("==========================================");

        CourseConcurrente course = new CourseConcurrente(nom, distance);
        ExecutorService pool = Executors.newFixedThreadPool(3);

        for (Voiture v : participants) {
            v.reinitialiserDistance();
            pool.submit(new VoitureRunnable(v, course, 500));
        }

        pool.shutdown();
        try {
            if (!pool.awaitTermination(1, TimeUnit.MINUTES)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        course.afficherClassement();
    }
}
