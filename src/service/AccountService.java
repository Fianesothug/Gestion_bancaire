package service;

import model.Account;
import model.Client;

import exception.OperationInvalidException;
import exception.FondsInsuffisantsException;
import exception.CompteIntrouvableException;

import java.util.HashMap;
import java.util.Map;

public class AccountService {
    private Map<String, Account> comptes;

    public AccountService() {
        this.comptes = new HashMap<>();
    }

//============================================================
// --------------------CREATION COMPTE -----------------------
//============================================================

    public Account creerCompte(String numero, Client client) throws OperationInvalidException {
        if (numero == null || numero.isEmpty()) {
            throw new OperationInvalidException("Numero de compte invalid");
        }

        if (comptes.containsKey(numero)) {
            throw new OperationInvalidException("Ce compte existe déja ");

        }

        Account compte = new Account(numero, client);
        comptes.put(numero, compte);
        return compte;

    }

    //=============================================================
    //-----------------RECUPERATION DE COMPTE----------------------
    //=============================================================

    public Account getCompte(String numero) throws CompteIntrouvableException {
        Account compte = comptes.get(numero);
        if (compte == null) {
            throw new CompteIntrouvableException("Compte Introuvable : " + numero);
        }


        return compte;
    }


    //=================================================================
    //-------------------------------DEPOT-----------------------------
    //=================================================================
    public void depot(String numero, double montant) throws OperationInvalidException, CompteIntrouvableException {
        if (montant <= 0) {
            throw new OperationInvalidException("le montant doit etre superieur à 0");
        }

        Account compte = getCompte(numero);
        compte.depot(montant);

    }


    //=================================================================
    //---------------------------RETRAIT-----------------------------
    //=================================================================


    public void retirer(String numero, double montant) throws Exception {
        if (montant <= 0) {
            throw new OperationInvalidException("le montant doit etre positif");
        }
        Account compte = comptes.get(numero);

        try {
            compte.retrait(montant);
        } catch (Exception e) {
            throw new FondsInsuffisantsException("Votre solde est insuffisant ");
        }
    }

    //=================================================================
    //---------------------------TRANSFERT-----------------------------
    //=================================================================

    public void transfert(String source, String destination, double montant) throws CompteIntrouvableException, FondsInsuffisantsException, OperationInvalidException {
        if (source.equals(destination)) {
            throw new OperationInvalidException("Transfert impossible vers le même compte");
        }

        if (montant <= 0) {
            throw new OperationInvalidException("Le montant doit etre superieur à 0");
        }

        Account compteSource = getCompte(source);
        Account compteDestination = getCompte(destination);

        try {
            compteSource.retrait(montant);

        } catch (Exception e) {
            throw new FondsInsuffisantsException("Votre solde est insuffisant ");
        }

        compteDestination.depot(montant);
    }

}
