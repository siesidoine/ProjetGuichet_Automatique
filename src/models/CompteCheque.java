package models;

public class CompteCheque extends Compte {

    private static final double LIMITE_RETRAIT = 1000;

    public CompteCheque(int numeroCompte, double solde) {
        super(numeroCompte, solde);
    }

    @Override
    public boolean retirer(double montant) {

        if (montant <= 0) return false;
        if (montant > LIMITE_RETRAIT) return false;
        if (montant % 10 != 0) return false;

        if (solde >= montant) {
            solde -= montant;
            return true;
        }

        return false;
    }
}