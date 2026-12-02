import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Session session = new Session();

        int handNumber = 1;
        boolean running = true;

        while (running) {
            System.out.println("\n===== Blackjack Score Tracker =====");
            System.out.println("1. Add Player");
            System.out.println("2. Record Hand");
            System.out.println("3. Show Scoreboard");
            System.out.println("4. Save Session");
            System.out.println("5. Load Session");
            System.out.println("6. Quit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter player name: ");
                    String name = scanner.nextLine();

                    try {
                        session.addPlayer(name);
                        System.out.println("Player added successfully.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case "2":
                    if (session.getPlayers().isEmpty()) {
                        System.out.println("Add players first.");
                        break;
                    }

                    System.out.println("Hand #" + handNumber);

                    for (Player player : session.getPlayers()) {
                        boolean validResult = false;

                        while (!validResult) {
                            System.out.print(
                                    player.getName() + " (win/loss/push/blackjack): ");

                            String result = scanner.nextLine().trim().toLowerCase();

                            try {
                                session.recordHand(
                                        handNumber,
                                        player.getName(),
                                        result);

                                validResult = true;

                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }

                    handNumber++;

                    System.out.println("Hand recorded successfully.");
                    break;

                case "3":
                    System.out.println("\n===== Scoreboard =====");

                    System.out.printf(
                            "%-15s %8s %8s %8s %10s%n",
                            "Player", "Wins", "Losses", "Pushes", "Points");

                    for (Player player : session.getPlayers()) {
                        System.out.printf(
                                "%-15s %8d %8d %8d %10.1f%n",
                                player.getName(),
                                player.getWins(),
                                player.getLosses(),
                                player.getPushes(),
                                player.getNetPoints());
                    }

                    break;

                case "4":
                    try {
                        CsvStorage.save(session, "session.csv");
                        System.out.println("Session saved successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to save session: " + e.getMessage());
                    }
                    break;

                case "5":
                    try {
                        session = CsvStorage.load("session.csv");

                        handNumber = 1;

                        for (Hand hand : session.getHands()) {
                            if (hand.handNumber() >= handNumber) {
                                handNumber = hand.handNumber() + 1;
                            }
                        }

                        System.out.println("Session loaded successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to load session: " + e.getMessage());
                    }
                    break;

                case "6":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 1 to 6.");
            }
        }

        scanner.close();
    }
}