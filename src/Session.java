import java.util.ArrayList;

public class Session {
    private final ArrayList<Player> players;
    private final ArrayList<Hand> hands;

    public Session() {
        players = new ArrayList<>();
        hands = new ArrayList<>();
    }

    public void addPlayer(String name) {
    if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("Player name cannot be empty.");
    }

    name = name.trim();

    if (name.contains(",") || name.contains("\"") ||
            name.contains("\n") || name.contains("\r")) {
        throw new IllegalArgumentException("Player name contains invalid characters.");
    }

    if (findPlayer(name) != null) {
        throw new IllegalArgumentException("Player already exists.");
    }

    players.add(new Player(name));
}

    public Player findPlayer(String name) {
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }
        return null;
    }

    public void recordHand(int handNumber, String playerName, String result) {
        Player player = findPlayer(playerName);

        if (player == null) {
            throw new IllegalArgumentException("Player not found");
        }

        double points = Scoring.calculatePoints(result);

        switch (result.toLowerCase()) {
            case "win":
            case "blackjack":
                player.addWin();
                break;
            case "loss":
                player.addLoss();
                break;
            case "push":
                player.addPush();
                break;
        }

        player.addPoints(points);

        hands.add(new Hand(
            handNumber,
            player.getName(),
            result.toLowerCase(),
            points
        ));
    }

    public ArrayList<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public ArrayList<Hand> getHands() {
        return new ArrayList<>(hands);
    }
}