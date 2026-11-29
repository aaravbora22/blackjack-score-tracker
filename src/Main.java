import java.util.Scanner;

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
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter player name: ");
                    String name = scanner.nextLine();

                    session.addPlayer(name);

                    System.out.println("Player added successfully.");
                    break;

                case "2":
                    if (session.getPlayers().isEmpty()) {
                        System.out.println("Add players first.");
                        break;
                    }

                    System.out.println("Hand #" + handNumber);

                    for (Player player : session.getPlayers()) {
                        System.out.print(
                                player.getName() + " (win/loss/push/blackjack): ");

                        String result = scanner.nextLine();

                        session.recordHand(
                                handNumber,
                                player.getName(),
                                result);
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
                    System.out.println("Save feature coming soon.");
                    break;

                case "5":
                    System.out.println("Load feature coming soon.");
                    break;

                case "6":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}