import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionTest {

    @Test
    public void testAddPlayer() {
        Session session = new Session();

        session.addPlayer("Aarav");

        assertEquals(1, session.getPlayers().size());
        assertEquals("Aarav", session.getPlayers().get(0).getName());
    }

    @Test
    public void testDuplicatePlayer() {
        Session session = new Session();

        session.addPlayer("Aarav");

        assertThrows(IllegalArgumentException.class, () -> {
            session.addPlayer("aarav");
        });

        assertEquals(1, session.getPlayers().size());
    }

    @Test
    public void testEmptyName() {
        Session session = new Session();

        assertThrows(IllegalArgumentException.class, () -> {
            session.addPlayer("");
        });

        assertEquals(0, session.getPlayers().size());
    }

    @Test
    public void testWhitespaceName() {
        Session session = new Session();

        assertThrows(IllegalArgumentException.class, () -> {
            session.addPlayer("   ");
        });

        assertEquals(0, session.getPlayers().size());
    }

    @Test
    public void testInvalidName() {
        Session session = new Session();

        assertThrows(IllegalArgumentException.class, () -> {
            session.addPlayer("Alex,Bob");
        });

        assertEquals(0, session.getPlayers().size());
    }

    @Test
    public void testTrimmedName() {
        Session session = new Session();

        session.addPlayer("  Alex  ");

        assertEquals(1, session.getPlayers().size());
        assertEquals("Alex", session.getPlayers().get(0).getName());
    }

    @Test
    public void testUnknownPlayer() {
        Session session = new Session();

        assertThrows(IllegalArgumentException.class, () -> {
            session.recordHand(1, "Alex", "win");
        });

        assertEquals(0, session.getHands().size());
    }
}