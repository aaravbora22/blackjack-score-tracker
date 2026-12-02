import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvStorage {

    public static void save(Session session, String fileName)
            throws IOException {

        try (BufferedWriter writer =
                Files.newBufferedWriter(Path.of(fileName))) {

            writer.write("hand_number,player,result,points");
            writer.newLine();

            for (Player player : session.getPlayers()) {
                writer.write("0," + player.getName() + ",player,0.0");
                writer.newLine();
            }

            for (Hand hand : session.getHands()) {
                writer.write(
                    hand.handNumber() + "," +
                    hand.playerName() + "," +
                    hand.result() + "," +
                    hand.points()
                );

                writer.newLine();
            }
        }
    }

    public static Session load(String fileName)
            throws IOException {

        Session session = new Session();

        try (BufferedReader reader =
                Files.newBufferedReader(Path.of(fileName))) {

            String header = reader.readLine();

            if (!"hand_number,player,result,points".equals(header)) {
                throw new IOException("Invalid CSV header.");
            }

            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",", -1);

                if (values.length != 4) {
                    throw new IOException("Invalid CSV row.");
                }

                int handNumber = Integer.parseInt(values[0]);
                String playerName = values[1];
                String result = values[2];
                double points = Double.parseDouble(values[3]);

                if (session.findPlayer(playerName) == null) {
                    session.addPlayer(playerName);
                }

                if (handNumber == 0 && result.equals("player")) {
                    if (points != 0.0) {
                        throw new IOException("Invalid player row.");
                    }
                    continue;
                }

                if (handNumber <= 0) {
                    throw new IOException("Invalid hand number.");
                }

                if (points != Scoring.calculatePoints(result)) {
                    throw new IOException("Incorrect points in CSV.");
                }

                session.recordHand(
                    handNumber,
                    playerName,
                    result.trim().toLowerCase()
                );
            }

        } catch (IllegalArgumentException e) {
            throw new IOException("Invalid CSV data.", e);
        }

        return session;
    }
}