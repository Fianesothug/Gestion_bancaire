package app;

import model.Client;
import service.AccountService;

public class Main {

    public static void main(String[] args) {

        // ----------- BANNIÈRE D'APPLICATION -----------
        afficherBanniere();

        // ----------- INITIALISATION DES DONNÉES -----------

        AccountService service = new AccountService();

        try {
            // Création de comptes de test
            service.creerCompte("CPT001", new Client("CL001", "Alice Keita", "alice@example.com"));
            service.creerCompte("CPT002", new Client("CL002", "Moussa Traoré", "moussa@example.com"));
            service.creerCompte("CPT003", new Client("CL003", "Fatou Ouédraogo", "fatou@example.com"));

            // Quelques crédits initiaux
            service.depot("CPT001", 50000);
            service.depot("CPT002", 120000);
            service.depot("CPT003", 80000);

        } catch (Exception e) {
            System.out.println("Erreur d'initialisation : " + e.getMessage());
        }

        // ----------- LANCEMENT DE L'APPLICATION -----------

        BankAppConsole consoleApp = new BankAppConsole();

        // On réinjecte le service contenant les données déjà créées
        consoleApp.injectService(service);

        consoleApp.run();
    }


    // ----------- MÉTHODE POUR LA BANNIÈRE -----------

    private static void afficherBanniere() {
        System.out.println("\n========================================");
        System.out.println("     BANKING SYSTEM APP - JAVA EDITION   ");
        System.out.println("========================================");
        System.out.println("        Projet d’apprentissage Java       ");
        System.out.println("----------------------------------------\n");
    }
}
