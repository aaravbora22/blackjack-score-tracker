import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

        String fileName =
            tempDir.resolve("test.csv").toString();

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
}