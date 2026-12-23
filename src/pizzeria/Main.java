package pizzeria;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readChoice(scanner);

            switch (choice) {
                case 1 -> startSimulation();
                case 2 -> showReports();
                case 3 -> {
                    System.out.println("Au revoir !");
                    running = false;
                }
                default -> System.out.println("Choix invalide : entrez 1, 2 ou 3.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== PIZZERIA ===");
        System.out.println("1. Lancer la simulation");
        System.out.println("2. Afficher les rapports");
        System.out.println("3. Quitter");
    }

    // Returns the number typed, -1 if it is not a number, 3 (quit) if input is closed
    private static int readChoice(Scanner scanner) {
        System.out.print("Votre choix : ");
        if (!scanner.hasNextLine()) {
            return 3;
        }
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void startSimulation() {
        // TODO: create the Board, start Customer and Cook threads, join, close the Board
        System.out.println("[TODO] Simulation pas encore implémentée.");
    }

    private static void showReports() {
        // TODO: call the Streams reports (Reports class)
        System.out.println("[TODO] Rapports pas encore implémentés.");
    }
}
