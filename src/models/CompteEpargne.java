package models;

public class CompteEpargne extends Compte {

    public CompteEpargne(int numeroCompte, double solde) {
        super(numeroCompte, solde);
    }

    @Override
    public boolean retirer(double montant) {

        if (montant > 0 && solde >= montant) {
            solde -= montant;
            return true;
        }

        return false;
    }
}