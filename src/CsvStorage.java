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

        reader.readLine();

        String line;

        while ((line = reader.readLine()) != null) {
            String[] values = line.split(",");

            int handNumber = Integer.parseInt(values[0]);
            String playerName = values[1];
            String result = values[2];

            if (session.findPlayer(playerName) == null) {
                session.addPlayer(playerName);
            }

            session.recordHand(
                handNumber,
                playerName,
                result
            );
        }
    }

    return session;
}
}