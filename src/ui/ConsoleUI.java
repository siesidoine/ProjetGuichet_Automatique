package ui;

import models.*;
import services.*;

import java.util.*;

public class ConsoleUI {

    private Scanner sc = new Scanner(System.in);

    private List<Client> clients = new ArrayList<>();
    private Map<Integer, Compte> comptes = new HashMap<>();

    private AuthService authService = new AuthService();
    private CompteService compteService = new CompteService();
    private TransactionService transactionService = new TransactionService();

    public ConsoleUI() {

        // CLIENT TEST
     Client c1 = new Client(
        1,
        "Hien",
        "Sidoine",
        "8190000000",
        "test@test.com",
        "1234"
        
     );
        clients.add(c1);

        comptes.put(1001, new CompteCheque(1001, 500));
    }

    public void start() {

        while (true) {

            System.out.println("\n=== GUICHET AUTOMATIQUE ===");
            System.out.println("1. Client");
            System.out.println("2. Admin");
            System.out.println("3. Quitter");

            int choix = sc.nextInt();

            if (choix == 1) menuClient();
            else if (choix == 2) menuAdmin();
            else break;
        }
    }

    // ============= CLIENT =============
    private void menuClient() {

        System.out.print("Code client: ");
        int code = sc.nextInt();

        System.out.print("NIP: ");
        String nip = sc.next();

        Client client = authService.login(clients, code, nip);

        if (client == null) {
            System.out.println("Accès refusé !");
            return;
        }

        while (true) {

            System.out.println("\n--- MENU CLIENT ---");
            System.out.println("1. Déposer");
            System.out.println("2. Retirer");
            System.out.println("3. Solde");
            System.out.println("4. Historique");
            System.out.println("5. Quitter");

            int choix = sc.nextInt();

            Compte compte = comptes.get(1001);

            switch (choix) {

                case 1 -> {
                    System.out.print("Montant: ");
                    double m = sc.nextDouble();
                    compteService.deposer(compte, m);
                    transactionService.add("DEPOT", m, 1001);
                }

                case 2 -> {
                    System.out.print("Montant: ");
                    double m = sc.nextDouble();
                    if (compteService.retirer(compte, m)) {
                        transactionService.add("RETRAIT", m, 1001);
                    } else {
                        System.out.println("Refusé !");
                    }
                }

                case 3 -> System.out.println("Solde: " + compte.getSolde());

                case 4 -> transactionService.show();

                case 5 -> { return; }
            }
        }
    }

    // ============ ADMIN ============
    private void menuAdmin() {

        System.out.println("\n--- ADMIN ---");
        System.out.println("1. Voir transactions");
        System.out.println("2. Ajouter client");
        System.out.println("3. Quitter");

        int choix = sc.nextInt();

        switch (choix) {

            case 1 -> transactionService.show();

            case 2 -> {
                System.out.print("Code: ");
                int code = sc.nextInt();
                System.out.print("Nom: ");
                String nom = sc.next();
                System.out.print("Prenom: ");
                String prenom = sc.next();
                System.out.print("NIP: ");
                String nip = sc.next();

                System.out.print("Téléphone : ");
                String telephone = sc.next();

                System.out.print("Courriel : ");
                String courriel = sc.next();

             clients.add(new Client(
                code,
                nom,
                prenom,
                telephone,
                courriel,
                nip
             ));
                System.out.println("Client ajouté !");
            }
        }
    }
}