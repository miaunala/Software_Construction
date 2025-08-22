import junit.framework.TestCase;

public class RedPlayerTest extends TestCase {

    public void setUp() throws Exception {
        super.setUp();
    }

    public void tearDown() throws Exception {
    }

    public void testGetTurn() {
        RedPlayer tester = new RedPlayer(new Player());
        boolean result = tester.getTurn();
        assertTrue(result);
    }

    public void testChangeTurn() {
        RedPlayer tester = new RedPlayer(new Player());
        String pau = tester.getTurnStr();
        assertEquals("Red", pau);
    }

    public void testGetTurnStr() {
    }
}