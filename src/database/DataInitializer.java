package database;

import java.sql.Connection;
import java.sql.Statement;

public class DataInitializer {

    public static void initialize() {

        Connection conn = DatabaseConnection.getConnection();

        try (Statement stmt = conn.createStatement()) {

            // Table clients
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS clients (
                    codeClient INTEGER PRIMARY KEY,
                    nom TEXT,
                    prenom TEXT,
                    telephone TEXT,
                    courriel TEXT,
                    nip TEXT,
                    bloque INTEGER
                )
            """);

            // Table transactions
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS transactions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    type TEXT,
                    montant REAL,
                    numeroCompte INTEGER,
                    date TEXT
                )
            """);

            // Table comptes
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS comptes (
                    numeroCompte INTEGER PRIMARY KEY,
                    solde REAL,
                    type TEXT
                )
            """);

            System.out.println("Base de données initialisée !");

        } catch (Exception e) {
            System.out.println("Erreur init DB : " + e.getMessage());
        }
    }
}