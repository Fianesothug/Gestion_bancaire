Banking System App – Java

Une application Java orientée objet simulant un système bancaire simple et extensible.
Ce projet vise à renforcer la maîtrise des fondamentaux Java par la pratique : classes, héritage, encapsulation, exceptions, collections, architecture propre et tests unitaires.

🚀 Fonctionnalités

Création de comptes bancaires (courant, épargne, etc.)

Dépôt et retrait d’argent

Vérification de solde et gestion des exceptions

Transfert entre comptes

Suivi de l’historique des transactions

Gestion des clients

Organisation du code selon une architecture claire

/=====================================================================/
             📦 Structure du projet
/===================================================================/            
src/
│
├── app/
│   ├── Main.java               # Bannière + initialisation + lancement du menu
│   └── BankAppConsole.java     # Menu console avancé
│
├── service/
│   └── AccountService.java     # Logique métier
│
├── model/
│   ├── Account.java            # Entité Compte
│   ├── Client.java             # Entité Client
│   └── Transaction.java        # Historique d'opérations
│
└── exception/
    ├── CompteIntrouvableException.java
    ├── FondsInsuffisantsException.java
    └── OperationInvalideException.java

/======================================================/
    🛠️ Technologies utilisées
/=====================================================/
    
    

Java 17+

JUnit 5 – pour les tests

Maven ou Gradle – gestion du projet (au choix)


1. Cloner le projet
git clone https://github.com/Fianesothug/Gestion_bancaire.git

2. Compiler
 mvn clean compile
3. Lancer
mvn exec:java -Dexec.mainClass="app.Main"

4.🧪 Exécution des tests
mvn test

/======================================================/
🎯 Objectifs pédagogiques

Renforcer la compréhension des concepts objet (abstraction, héritage, polymorphisme)

Manipuler les collections Java pour gérer les comptes et transactions

Maîtriser les exceptions personnalisées

Structurer un projet Java de manière professionnelle

Préparer l’intégration future avec Spring Boot

🚧 Améliorations possibles

Sauvegarde des comptes (fichier, JSON, base de données)

Interface graphique (JavaFX)

Version API REST (Spring Boot)

Système d’authentification simple

Logs (SLF4J)
📄 Licence

Libre d’utilisation, d’adaptation et d’amélioration.


