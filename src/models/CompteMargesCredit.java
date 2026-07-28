package models;

public class CompteMargesCredit extends Compte {

    private double limiteCredit;

    public CompteMargesCredit(int numeroCompte, double solde, double limiteCredit) {
        super(numeroCompte, solde);
        this.limiteCredit = limiteCredit;
    }

    @Override
    public boolean retirer(double montant) {

        if (montant <= 0) return false;

        if (solde - montant >= -limiteCredit) {
            solde -= montant;
            return true;
        }

        return false;
    }

    public void ajouterInteret(double taux) {
        solde -= Math.abs(solde * taux);
    }
}