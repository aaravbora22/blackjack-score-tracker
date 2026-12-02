import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScoringTest {

    @Test
    public void testWin() {
        assertEquals(1.0, Scoring.calculatePoints("win"));
    }

    @Test
    public void testInvalidResult() {
        assertThrows(IllegalArgumentException.class, () -> {
            Scoring.calculatePoints("banana");
        });
    }

    @Test
    public void testEmptyResult() {
        assertThrows(IllegalArgumentException.class, () -> {
            Scoring.calculatePoints("");
        });
    }

    @Test
    public void testResultWithSpaces() {
        assertEquals(1.0, Scoring.calculatePoints("  WIN  "));
    }

    @Test
    public void testLoss() {
        assertEquals(-1.0, Scoring.calculatePoints("loss"));
    }

    @Test
    public void testPush() {
        assertEquals(0.0, Scoring.calculatePoints("push"));
    }

    @Test
    public void testBlackjack() {
        assertEquals(1.5, Scoring.calculatePoints("blackjack"));
    }

    @Test
    public void testUpperCase() {
        assertEquals(1.0, Scoring.calculatePoints("WIN"));
    }
}