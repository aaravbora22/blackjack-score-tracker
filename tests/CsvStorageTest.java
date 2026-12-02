import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.nio.file.Files;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Path;

public class CsvStorageTest {

    @TempDir
    Path tempDir;

    @Test
    public void testSaveAndLoad() throws IOException {
        Session original = new Session();

        original.addPlayer("Aarav");
        original.recordHand(1, "Aarav", "blackjack");
        original.recordHand(2, "Aarav", "loss");

        String fileName = tempDir.resolve("test.csv").toString();

        CsvStorage.save(original, fileName);

        Session loaded = CsvStorage.load(fileName);

        assertEquals(1, loaded.getPlayers().size());
        assertEquals(2, loaded.getHands().size());
        assertEquals(original.getHands(), loaded.getHands());

        Player player = loaded.findPlayer("Aarav");

        assertEquals(1, player.getWins());
        assertEquals(1, player.getLosses());
        assertEquals(0, player.getPushes());
        assertEquals(0.5, player.getNetPoints());

    }

    @Test
    public void testPlayersWithoutHands() throws IOException {
        Session original = new Session();

        original.addPlayer("Aarav");
        original.addPlayer("Alex");

        String fileName = tempDir.resolve("players.csv").toString();

        CsvStorage.save(original, fileName);

        Session loaded = CsvStorage.load(fileName);

        assertEquals(2, loaded.getPlayers().size());
        assertEquals(0, loaded.getHands().size());
        assertEquals(0.0, loaded.findPlayer("Aarav").getNetPoints());
        assertEquals(0.0, loaded.findPlayer("Alex").getNetPoints());
    }

    @Test
    public void testInvalidHeader() throws IOException {
        Path file = tempDir.resolve("invalid.csv");

        Files.writeString(file, "invalid,header\n");

        assertThrows(IOException.class, () -> {
            CsvStorage.load(file.toString());
        });
    }

    @Test
    public void testIncorrectPoints() throws IOException {
        Path file = tempDir.resolve("incorrect.csv");

        Files.writeString(
                file,
                "hand_number,player,result,points\n" +
                        "1,Aarav,win,100.0\n");

        assertThrows(IOException.class, () -> {
            CsvStorage.load(file.toString());
        });
    }

    @Test
    public void testMultiplePlayers() throws IOException {
        Session original = new Session();

        original.addPlayer("Aarav");
        original.addPlayer("Alex");

        original.recordHand(1, "Aarav", "win");
        original.recordHand(1, "Alex", "push");

        String fileName = tempDir.resolve("multiple.csv").toString();

        CsvStorage.save(original, fileName);

        Session loaded = CsvStorage.load(fileName);

        assertEquals(2, loaded.getPlayers().size());
        assertEquals(2, loaded.getHands().size());
        assertEquals(original.getHands(), loaded.getHands());

        assertEquals(1, loaded.findPlayer("Aarav").getWins());
        assertEquals(1.0, loaded.findPlayer("Aarav").getNetPoints());

        assertEquals(1, loaded.findPlayer("Alex").getPushes());
        assertEquals(0.0, loaded.findPlayer("Alex").getNetPoints());
    }
}