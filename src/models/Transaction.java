package models;

import java.time.LocalDateTime;

public class Transaction {

    private int id;
    private String type;
    private double montant;
    private LocalDateTime date;
    private int numeroCompte;

    public Transaction(int id, String type, double montant, int numeroCompte) {
        this.id = id;
        this.type = type;
        this.montant = montant;
        this.numeroCompte = numeroCompte;
        this.date = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getType() { return type; }
    public double getMontant() { return montant; }
    public int getNumeroCompte() { return numeroCompte; }

    @Override
    public String toString() {
        return date + " | " + type + " | " + montant;
    }
}