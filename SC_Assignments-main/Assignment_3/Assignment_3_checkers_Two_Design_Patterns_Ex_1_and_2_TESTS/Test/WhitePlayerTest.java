import junit.framework.TestCase;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class WhitePlayerTest extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testGetTurn() {
        WhitePlayer tester = new WhitePlayer(new Player());
        boolean result = tester.getTurn();
        assertFalse(result);
        //assertEquals(true, WhitePlayer.getTurn());
//        boolean result = WhitePlayer.getTurn(PlayerState);
//        boolean turn = true;
//        assertTrue(turn);
////        Boolean turn = false;
//        boolean res = this.getTurn()
//        assertFalse(turn);
//        WhitePlayer miau = new WhitePlayer();
//        boolean result = WhitePlayer.getTurn();
//        assertFalse(result);

    }

    @Test
    public void testChangeTurn() {
        WhitePlayer tester = new WhitePlayer(new Player());
        String pau = tester.getTurnStr();
        assertEquals("White", pau);
    }

    @Test
    public void testGetTurnStr() {
    }
}