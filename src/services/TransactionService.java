package services;

import models.Transaction;
import java.util.ArrayList;
import java.util.List;

public class TransactionService {

    private List<Transaction> transactions = new ArrayList<>();
    private int idCounter = 1;

    public void add(String type, double montant, int compte) {

        Transaction t = new Transaction(idCounter++, type, montant, compte);
        transactions.add(t);
    }

    public void show() {
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}