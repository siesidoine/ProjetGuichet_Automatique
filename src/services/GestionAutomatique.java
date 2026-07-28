package services;

public class GestionAutomatique {

    private double argentGuichet;
    private boolean ouvert;

    public GestionAutomatique(double argentInitial) {
        this.argentGuichet = argentInitial;
        this.ouvert = true;
    }

    public boolean retirerArgent(double montant) {

        if (!ouvert) return false;

        if (montant > 0 && argentGuichet >= montant) {
            argentGuichet -= montant;
            return true;
        }

        return false;
    }

    public void ajouterArgent(double montant) {
        argentGuichet += montant;
    }

    public void fermerGuichet() {
        ouvert = false;
    }

    public boolean isOuvert() {
        return ouvert;
    }

    public double getArgentGuichet() {
        return argentGuichet;
    }
}