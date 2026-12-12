# Course automobile en Java

Projet transversal de L3 MIAGE (Université Paris Nanterre, 2026-2027) : simulation d'une course automobile en Java, en version séquentielle puis concurrente, avec un pipeline d'intégration continue Jenkins et un déploiement Docker.

## Contenu du dépôt

- `src/` : code source Java
  - `Voiture`, `Course`, `Participation`, `GestionCourses` : modèle de l'application
  - `ConsoleCourse` : menu console et mode automatique
  - `VoitureRunnable`, `CourseConcurrente`, `MainConcurrent` : version concurrente (threads, `synchronized`, `join`, `ExecutorService`)
- `Jenkinsfile` : pipeline d'intégration continue
- `Dockerfile` : construction de l'image de l'application
- `rapport/` : partie 3 du rapport (DevOps) et captures d'écran
- `Course_Automobile_P1_Analyse_UML.pdf` : analyse et diagrammes UML (partie 1)

## Prérequis

- Java 21 (JDK)
- Docker et Jenkins pour la partie DevOps

## Compiler et lancer

```
javac -d out src/*.java
```

| Commande | Rôle |
|---|---|
| `java -cp out ConsoleCourse` | menu interactif |
| `java -cp out ConsoleCourse --auto` | course de démonstration, sans saisie |
| `java -cp out MainConcurrent` | version concurrente (un thread par voiture, puis pool de 3 threads) |

Menu interactif : ajouter, lister, rechercher, modifier et supprimer une voiture, configurer une course, démarrer la course, consulter les résultats et la configuration.

## Docker

```
docker build -t course-automobile .
docker run --name course-automobile course-automobile
```

Le conteneur lance la course en mode automatique, affiche le déroulement, le classement et le gagnant, puis s'arrête avec le code de sortie 0.

## Intégration continue (Jenkins)

Le job est un Multibranch Pipeline : chaque branche qui contient le Jenkinsfile a son propre pipeline. Jenkins vérifie le dépôt toutes les 5 minutes (`pollSCM`) et lance un build à chaque nouveau commit.

Étapes : Compilation, Tests, Image Docker, Conteneur. Si une étape échoue, les suivantes ne s'exécutent pas.

## Organisation Git

- `main` : versions validées uniquement (tag `v1.0.0`)
- `develop` : branche d'intégration
- une branche par tâche (`feat/...`, `fix/...`, `docs/...`), fusionnée dans `develop` par pull request
- `main` et `develop` sont protégées par une règle GitHub : pull request obligatoire, force push et suppression interdits
- suivi des tâches dans GitHub Projects (Todo, In Progress, Done)

## Équipe

| Partie | Rôle | Membre |
|---|---|---|
| P1 | Analyse et UML | Hichem Bachir |
| P2 | Java séquentiel | Ayoub Ouajjou |
| P3 | Programmation concurrente | Kader Cherfaoui |
| P4 | DevOps (Git, Jenkins, Docker) | Anasse Bouydarne |
Démonstration du pipeline
