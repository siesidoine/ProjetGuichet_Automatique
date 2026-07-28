package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static Connection conn;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (Exception e) {
            System.out.println("Driver SQLite introuvable");
        }
    }

    public static Connection getConnection() {

        if (conn == null) {
            try {
                conn = DriverManager.getConnection("jdbc:sqlite:guichet.db");
                System.out.println("Connexion SQLite OK");
            } catch (Exception e) {
                System.out.println("Erreur connexion : " + e.getMessage());
            }
        }

        return conn;
    }
}