
package app;

import java.util.InputMismatchException;
import java.util.Scanner;
import exception.CompteIntrouvableException;
import exception.FondsInsuffisantsException;
import exception.OperationInvalidException;
import model.Client;
import service.AccountService;

public class BankAppConsole {

    private Scanner scanner;
    private AccountService service;

    public BankAppConsole() {
        scanner = new Scanner(System.in);
        service = new AccountService();
    }

    public void run() {
        while (true) {
            afficherMenuPrincipal();
            int choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 1 -> menuComptes();
                case 2 -> menuOperations();
                case 3 -> menuHistorique();
                case 0 -> {
                    System.out.println("Fermeture du programme...");
                    return;
                }
                default -> System.out.println("Option invalide.");
            }
        }
    }

    private void afficherMenuPrincipal() {
        System.out.println("\n===== SYSTEME BANCAIRE =====");
        System.out.println("1. Gestion des comptes");
        System.out.println("2. Opérations bancaires");
        System.out.println("3. Historique");
        System.out.println("0. Quitter");
    }

    // -----------------------------------------------------------
    // MENU COMPTES
    // -----------------------------------------------------------

    private void menuComptes() {
        while (true) {
            System.out.println("\n--- GESTION DES COMPTES ---");
            System.out.println("1. Créer un compte");
            System.out.println("2. Rechercher un compte");
            System.out.println("0. Retour");

            int choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 1 -> creerCompte();
                case 2 -> rechercherCompte();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Option invalide.");
            }
        }
    }

    private void creerCompte() {
        System.out.println("\n=== Création d'un compte ===");

        String numero = lireString("Numéro de compte : ");
        String id = lireString("ID client : ");
        String nom = lireString("Nom client : ");
        String email = lireString("Email client : ");

        try {
            Client client = new Client(id, nom, email);
            service.creerCompte(numero, client);
            System.out.println("Compte créé avec succès !");
        } catch (OperationInvalidException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void rechercherCompte() {
        System.out.println("\n=== Rechercher un compte ===");

        String numero = lireString("Numéro du compte : ");

        try {
            var compte = service.getCompte(numero);
            System.out.println("Compte trouvé : ");
            System.out.println("Client : " + compte.getClient().getNom());
            System.out.println("Solde : " + compte.getSolde());
        } catch (CompteIntrouvableException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // -----------------------------------------------------------
    // MENU OPERATIONS
    // -----------------------------------------------------------

    private void menuOperations() {
        while (true) {
            System.out.println("\n--- OPERATIONS BANCAIRES ---");
            System.out.println("1. Dépôt");
            System.out.println("2. Retrait");
            System.out.println("3. Transfert");
            System.out.println("0. Retour");

            int choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 1 -> operationDepot();
                case 2 -> operationRetrait();
                case 3 -> operationTransfert();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Option invalide.");
            }
        }
    }

    private void operationDepot() {
        System.out.println("\n=== Dépôt ===");

        String numero = lireString("Numéro compte : ");
        double montant = lireDouble("Montant : ");

        try {
            service.depot(numero, montant);
            System.out.println("Dépôt effectué avec succès !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void operationRetrait() {
        System.out.println("\n=== Retrait ===");

        String numero = lireString("Numéro compte : ");
        double montant = lireDouble("Montant : ");

        try {
            service.retirer(numero, montant);
            System.out.println("Retrait effectué !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void operationTransfert() {
        System.out.println("\n=== Transfert ===");

        String src = lireString("Compte source : ");
        String dest = lireString("Compte destination : ");
        double montant = lireDouble("Montant : ");

        try {
            service.transfert(src, dest, montant);
            System.out.println("Transfert réussi !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // -----------------------------------------------------------
    // MENU HISTORIQUE
    // -----------------------------------------------------------

    private void menuHistorique() {
        System.out.println("\n=== Historique des transactions ===");

        String numero = lireString("Numéro du compte : ");

        try {
            var compte = service.getCompte(numero);
            var liste = compte.getTransactions();

            if (liste.isEmpty()) {
                System.out.println("Aucune transaction.");
                return;
            }

            for (var t : liste) {
                System.out.println("- " + t.getDate() + " | " + t.getType() + " | " + t.getMontant());
            }

        } catch (CompteIntrouvableException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // -----------------------------------------------------------
    // UTILITAIRES LECTURE SECURISEE
    // -----------------------------------------------------------

    private int lireEntier(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }

    private double lireDouble(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un montant valide.");
            }
        }
    }

    private String lireString(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }


    // rendre AccountService injectable dans la console
    public void injectService(AccountService service) {
        this.service = service;
    }


}
