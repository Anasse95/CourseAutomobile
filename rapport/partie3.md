question 1 : Le working directory est la copie de travail, c'est-à-dire les fichiers que l'on modifie. La staging area est une zone de préparation où l'on place avec git add les modifications à inclure dans le prochain commit. Le dépôt local, dans le dossier .git de la machine, contient l'historique complet des commits créés avec git commit.

question 2 : git commit enregistre les modifications indexées dans le dépôt local, sous forme d'un commit avec un message qui décrit la modification. Il permet de sauvegarder le travail petit à petit, mais seulement sur sa machine. git push envoie ces commits locaux vers le dépôt distant sur GitHub, ce qui les rend visibles pour les autres membres du groupe.

question 3 : Les branches permettent à chaque membre de travailler en parallèle sur sa propre fonctionnalité sans écraser ni mélanger le travail des autres. Une fois la fonctionnalité terminée, elle est relue puis fusionnée dans develop, la branche d'intégration. main ne reçoit que les versions validées et reste donc toujours stable. En cas de problème, il est facile d'isoler ou d'annuler une modification.

question 4 : Git est un logiciel de gestion de versions installé sur la machine : il enregistre l'historique des modifications du code et fonctionne en local, sans connexion. GitHub est une plateforme en ligne qui héberge des dépôts Git et ajoute des outils de collaboration : pull requests, gestion des accès, tableau de suivi (Projects) et issues.

