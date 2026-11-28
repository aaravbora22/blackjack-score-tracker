public class Player {
    private final String name;
    private int wins;
    private int losses;
    private int pushes;
    private double netPoints;

    public Player(String name) {
        this.name = name;
        this.wins = 0;
        this.losses = 0;
        this.pushes = 0;
        this.netPoints = 0.0;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getPushes() {
        return pushes;
    }

    public double getNetPoints() {
        return netPoints;
    }

    public void addWin() {
        wins++;
    }

    public void addLoss() {
        losses++;
    }

    public void addPush() {
        pushes++;
    }

    public void addPoints(double points) {
        netPoints += points;
    }
}