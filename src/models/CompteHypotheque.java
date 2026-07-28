package models;

public class CompteHypotheque extends Compte {

    private double montantDu;

    public CompteHypotheque(int numeroCompte, double solde, double montantDu) {
        super(numeroCompte, solde);
        this.montantDu = montantDu;
    }

    @Override
    public boolean retirer(double montant) {
        return false; // pas de retrait direct
    }

    public void payerHypotheque(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            montantDu -= montant;
        }
    }

    public double getMontantDu() {
        return montantDu;
    }
}