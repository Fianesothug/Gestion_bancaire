package model;

import java.time.LocalTime;

public class Transaction {
    private String id;
    private String type; // depot-retrait-transfert

    private double montant;
    private LocalTime date;

    public Transaction(String id, String type, double montant) {
        this.id = id;
        this.type = type;
        this.montant = montant;
        this.date = LocalTime.now();


    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getMontant() {
        return montant;
    }

    public LocalTime getDate() {
        return date;
    }
}
