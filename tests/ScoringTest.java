import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScoringTest {

    @Test
    public void testWin() {
        assertEquals(1.0, Scoring.calculatePoints("win"));
    }
}