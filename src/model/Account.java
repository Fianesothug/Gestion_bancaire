package model;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private String numero;
    private double solde;
    private Client client;
    private List<Transaction> transactions;// liste qui va contenir tout l'historique(depot-retrait ...)


    public Account(String numero, Client client) {
        this.numero = numero;
        this.solde = 0.0;
        this.client = client;
        this.transactions = new ArrayList<>(); // liste vide pour les futurs transactions
    }

    public String getNumero() {
        return numero;
    }

    public double getSolde() {
        return solde;
    }

    public Client getClient() {
        return client;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    // realiser un depot
    public void depot(double montant) {
        solde += montant;
        // ajoute une ligne dans l'historique & fonction utilitaire generant une chaine de caratere aleatoire
        transactions.add(new Transaction(java.util.UUID.randomUUID().toString(),

                "Depot",
                montant
        ));
    }


    // realiser un retrait avec exception
    public void retrait(double montant) throws Exception {
        if (montant > solde) {
            throw new Exception("Fonds insuffisants !");

        }
        solde -= montant;
        transactions.add(new Transaction(java.util.UUID.randomUUID().toString(),
                "Retrait",
                montant
        ));


    }

}
