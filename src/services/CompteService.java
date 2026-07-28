package services;

import models.Compte;

public class CompteService {

    public void deposer(Compte c, double m) {
        c.deposer(m);
    }

    public boolean retirer(Compte c, double m) {
        return c.retirer(m);
    }
}