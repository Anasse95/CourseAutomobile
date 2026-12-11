# Partie 3 - DevOps

## Exercice 1 - Question 1 : mise en œuvre

Le dépôt GitHub CourseAutomobile a été créé dès le début du projet. Il contient deux branches principales : main, qui ne reçoit que les versions validées, et develop, la branche d'intégration. Chaque tâche est développée sur une branche dédiée (par exemple feat/structure-projet, feat/jenkinsfile, feat/dockerfile, feat/concurrence, docs/p1-analyse-uml), puis fusionnée dans develop par une pull request. Chaque membre fait ses propres commits, avec des messages qui décrivent la modification. Les tâches sont suivies dans un tableau GitHub Projects (Todo, In Progress, Done), avec un responsable et une échéance par tâche.

[Capture à ajouter : historique des branches avec git log --oneline --graph --all]

[Capture à ajouter : tableau GitHub Projects, vue Kanban]

## Exercice 1 - Question 1 : incident sur main

Le 7/12, trois commits ont été faits directement sur main depuis le site GitHub (ajout du PDF de P1), sans branche ni pull request. Nous l'avons repéré avec git log origin/main, qui affiche l'auteur et la date de chaque commit. Aucun code n'a été touché. Nous n'avons pas réécrit l'historique, pour ne pas effacer ce travail. Pour éviter que ça recommence, nous avons créé une règle « Protection main et develop » (Settings → Rulesets), qui s'applique aux branches main et develop : une pull request est obligatoire, et les force push comme la suppression de ces branches sont interdits. Règle du groupe : chacun travaille sur sa branche, fait une pull request vers develop, et seule une version validée passe dans main.

![Historique de main](01-git-log-main.png)

![Règle de protection : nom et statut](02-protection-main-haut.png)

![Règle de protection : règles actives](03-protection-main-regles.png)

## Exercice 1 - Question 2

question 1 : Le working directory est la copie de travail, c'est-à-dire les fichiers que l'on modifie. La staging area est une zone de préparation où l'on place avec git add les modifications à inclure dans le prochain commit. Le dépôt local, dans le dossier .git de la machine, contient l'historique complet des commits créés avec git commit.

question 2 : git commit enregistre les modifications indexées dans le dépôt local, sous forme d'un commit avec un message qui décrit la modification. Il permet de sauvegarder le travail petit à petit, mais seulement sur sa machine. git push envoie ces commits locaux vers le dépôt distant sur GitHub, ce qui les rend visibles pour les autres membres du groupe.

question 3 : Les branches permettent à chaque membre de travailler en parallèle sur sa propre fonctionnalité sans écraser ni mélanger le travail des autres. Une fois la fonctionnalité terminée, elle est relue puis fusionnée dans develop, la branche d'intégration. main ne reçoit que les versions validées et reste donc toujours stable. En cas de problème, il est facile d'isoler ou d'annuler une modification.

question 4 : Git est un logiciel de gestion de versions installé sur la machine : il enregistre l'historique des modifications du code et fonctionne en local, sans connexion. GitHub est une plateforme en ligne qui héberge des dépôts Git et ajoute des outils de collaboration : pull requests, gestion des accès, tableau de suivi (Projects) et issues.

## Exercice 2 - Question 1 : mise en œuvre

Le Jenkinsfile, placé à la racine du dépôt, décrit un pipeline déclaratif. Jenkins récupère les sources sur GitHub (Checkout SCM), compile le projet avec javac -d out src/*.java (étape Compilation), puis exécute les tests (étape Tests). Chaque commande est lancée avec sh : si elle renvoie un code d'erreur, l'étape passe en échec et le pipeline s'arrête, donc rien n'est déployé.

Le job est un Multibranch Pipeline : Jenkins crée un job pour chaque branche qui contient un Jenkinsfile. Le déclenchement automatique utilise pollSCM('H/5 * * * *') : Jenkins vérifie le dépôt environ toutes les 5 minutes et lance un build à chaque nouveau commit. Jenkins tourne en local et n'est pas joignable depuis Internet, donc un webhook GitHub n'est pas possible.

[Capture à ajouter : exécution en échec (test volontairement cassé)]

[Capture à ajouter : exécution réussie après correction]

## Exercice 2 - Question 2

question 1 : L'intégration continue compile et teste automatiquement chaque modification poussée. La livraison continue produit en plus une version prête à être déployée, dont la mise en production se décide à la main. Le déploiement continu met automatiquement en production chaque version qui passe tous les tests.

question 2 : Le Jenkinsfile décrit le pipeline sous forme de code à la racine du dépôt. Il est versionné et relu comme le reste du code.

question 3 : Pour ne jamais déployer une version qui contient une erreur. Si un test échoue, le pipeline s'arrête avant le déploiement.

## Exercice 3 - Question 1 : image et conteneur

Le Dockerfile part de l'image eclipse-temurin:21-jdk, copie le dossier src, compile avec javac, puis lance la simulation en mode automatique avec java -cp out ConsoleCourse --auto (sans saisie utilisateur).

Commandes : docker build -t course-automobile . puis docker run --name course-automobile course-automobile

Dans le pipeline Jenkins, les étapes Image Docker (docker build) et Conteneur (docker run) ne s'exécutent qu'après la réussite de la compilation et des tests (voir la capture du pipeline dans l'exercice 4). L'application fonctionne après le déploiement : le conteneur affiche la course, le classement et le gagnant, puis s'arrête avec le code 0.

[Capture à ajouter : tag v1.0.0]

![Construction de l'image](04-docker-build.png)

## Exercice 3 - Question 2

question 1 : Une image est un modèle figé qui contient l'application et tout ce qu'il lui faut. Un conteneur est une instance de cette image en cours d'exécution.

question 2 : Le Dockerfile est la recette qui décrit la construction de l'image : image de base, fichiers copiés, compilation, commande de lancement.

question 3 : Docker garantit le même environnement partout (même version de Java, mêmes fichiers), isole l'application de la machine hôte et rend le déploiement reproductible.

## Exercice 4 - Question 1 : exploitation

Commandes : docker ps -a, docker logs course-automobile, docker inspect course-automobile --format='{{.State.ExitCode}}'. Le conteneur est arrêté normalement (Exited (0)), les logs affichent la sortie de la simulation et le code de sortie est 0.

![Image construite, conteneur, logs et code de sortie](05-docker-run-exploitation.png)

![Pipeline Jenkins de bout en bout](06-jenkins-pipeline-stages.png)

![Console du build : simulation et SUCCESS](07-jenkins-console-success.png)

## Exercice 4 - Question 2

question 1 : Deploy met en place la nouvelle version (construction de l'image et lancement du conteneur). Operate vérifie qu'elle tourne correctement (état du conteneur, code de sortie). Monitor observe son fonctionnement dans le temps grâce aux logs, pour détecter les erreurs.

question 2 : Les logs gardent la trace de ce qui s'est passé. Ils permettent de retrouver où et pourquoi une erreur s'est produite, sans devoir reproduire le problème.

question 3 : Non. Notre conteneur lance une simulation qui se termine quand la course est finie : il s'arrête normalement, avec le code de sortie 0. Ce n'est un échec que si le code de sortie est différent de 0.# Partie 3 - DevOps

## Exercice 1 - Question 1 : incident sur main

Le 7/12, trois commits ont été faits directement sur main depuis le site GitHub (ajout du PDF de P1), sans branche ni pull request. Nous l'avons repéré avec git log origin/main, qui affiche l'auteur et la date de chaque commit. Aucun code n'a été touché. Nous n'avons pas réécrit l'historique, pour ne pas effacer ce travail. Pour éviter que ça recommence, nous avons créé une règle « Protection main » : une pull request est obligatoire, et les force push comme la suppression de la branche sont interdits. Règle du groupe : chacun travaille sur sa branche, fait une pull request vers develop, et seule une version validée passe dans main.

![Historique de main](01-git-log-main.png)

![Règle de protection : nom et statut](02-protection-main-haut.png)

![Règle de protection : règles actives](03-protection-main-regles.png)

## Exercice 1 - Question 2

question 1 : Le working directory est la copie de travail, c'est-à-dire les fichiers que l'on modifie. La staging area est une zone de préparation où l'on place avec git add les modifications à inclure dans le prochain commit. Le dépôt local, dans le dossier .git de la machine, contient l'historique complet des commits créés avec git commit.

question 2 : git commit enregistre les modifications indexées dans le dépôt local, sous forme d'un commit avec un message qui décrit la modification. Il permet de sauvegarder le travail petit à petit, mais seulement sur sa machine. git push envoie ces commits locaux vers le dépôt distant sur GitHub, ce qui les rend visibles pour les autres membres du groupe.

question 3 : Les branches permettent à chaque membre de travailler en parallèle sur sa propre fonctionnalité sans écraser ni mélanger le travail des autres. Une fois la fonctionnalité terminée, elle est relue puis fusionnée dans develop, la branche d'intégration. main ne reçoit que les versions validées et reste donc toujours stable. En cas de problème, il est facile d'isoler ou d'annuler une modification.

question 4 : Git est un logiciel de gestion de versions installé sur la machine : il enregistre l'historique des modifications du code et fonctionne en local, sans connexion. GitHub est une plateforme en ligne qui héberge des dépôts Git et ajoute des outils de collaboration : pull requests, gestion des accès, tableau de suivi (Projects) et issues.

## Exercice 2 - Question 2

question 1 : L'intégration continue compile et teste automatiquement chaque modification poussée. La livraison continue produit en plus une version prête à être déployée, dont la mise en production se décide à la main. Le déploiement continu met automatiquement en production chaque version qui passe tous les tests.

question 2 : Le Jenkinsfile décrit le pipeline sous forme de code à la racine du dépôt. Il est versionné et relu comme le reste du code.

question 3 : Pour ne jamais déployer une version qui contient une erreur. Si un test échoue, le pipeline s'arrête avant le déploiement.

## Exercice 3 - Question 1 : image et conteneur

Commandes : docker build -t course-automobile . puis docker run --name course-automobile course-automobile

![Construction de l'image](04-docker-build.png)

## Exercice 3 - Question 2

question 1 : Une image est un modèle figé qui contient l'application et tout ce qu'il lui faut. Un conteneur est une instance de cette image en cours d'exécution.

question 2 : Le Dockerfile est la recette qui décrit la construction de l'image : image de base, fichiers copiés, compilation, commande de lancement.

question 3 : Docker garantit le même environnement partout (même version de Java, mêmes fichiers), isole l'application de la machine hôte et rend le déploiement reproductible.

## Exercice 4 - Question 1 : exploitation

Commandes : docker ps -a, docker logs course-automobile, docker inspect course-automobile --format='{{.State.ExitCode}}'. Le conteneur est arrêté normalement (Exited (0)), les logs affichent la sortie de la simulation et le code de sortie est 0.

![Image construite, conteneur, logs et code de sortie](05-docker-run-exploitation.png)

![Pipeline Jenkins de bout en bout](06-jenkins-pipeline-stages.png)

![Console du build : simulation et SUCCESS](07-jenkins-console-success.png)

## Exercice 4 - Question 2

question 1 : Deploy met en place la nouvelle version (construction de l'image et lancement du conteneur). Operate vérifie qu'elle tourne correctement (état du conteneur, code de sortie). Monitor observe son fonctionnement dans le temps grâce aux logs, pour détecter les erreurs.

question 2 : Les logs gardent la trace de ce qui s'est passé. Ils permettent de retrouver où et pourquoi une erreur s'est produite, sans devoir reproduire le problème (utilisation pour l'incident sur main).

question 3 : Non. Notre conteneur lance une simulation qui se termine quand la course est finie : il s'arrête normalement, avec le code de sortie 0. Ce n'est un échec que si le code de sortie est différent de 0.
