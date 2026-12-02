public class Scoring {

    public static double calculatePoints(String result) {
        switch (result.trim().toLowerCase()) {
            case "win":
                return 1.0;
            case "loss":
                return -1.0;
            case "push":
                return 0.0;
            case "blackjack":
                return 1.5;
            default:
                throw new IllegalArgumentException(
                        "Invalid result. Enter win, loss, push or blackjack.");
        }
    }
}