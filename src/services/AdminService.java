package services;

import models.*;

import java.util.List;

public class AdminService {

    public void creerClient(List<Client> clients, Client client) {
        clients.add(client);
    }

    public void creerCompte(Client client, Compte compte) {
        // simple version (tu peux connecter à une List ou DB)
        System.out.println("Compte ajouté pour client : " + client.getCodeClient());
    }

    public void afficherHistorique(List<Transaction> transactions) {
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public void payerInterets(CompteCheque compte, double taux) {
        double interet = compte.getSolde() * taux;
        compte.deposer(interet);
    }

    public void chargerInteretMarge(CompteMargesCredit compte, double taux) {
        compte.ajouterInteret(taux);
    }

    public void preleverHypotheque(CompteHypotheque compte, double montant) {
        compte.payerHypotheque(montant);
    }

    public void ajouterArgentGuichet(GestionAutomatique guichet, double montant) {
        guichet.ajouterArgent(montant);
    }

    public void fermerGuichet(GestionAutomatique guichet) {
        guichet.fermerGuichet();
    }
}