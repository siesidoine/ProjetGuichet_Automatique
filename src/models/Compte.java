package models;

public abstract class Compte {

    protected int numeroCompte;
    protected double solde;

    public Compte(int numeroCompte, double solde) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
    }

    public double getSolde() {
        return solde;
    }

    public int getNumeroCompte() {
        return numeroCompte;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        }
    }

    public abstract boolean retirer(double montant);
}