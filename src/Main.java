import database.DataInitializer;
import ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        DataInitializer.initialize();

        ConsoleUI app = new ConsoleUI();
        app.start();
    }
}