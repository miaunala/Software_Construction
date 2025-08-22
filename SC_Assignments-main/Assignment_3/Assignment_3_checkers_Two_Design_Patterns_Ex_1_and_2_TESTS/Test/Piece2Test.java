import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class Piece2Test extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testPromote() {
        Piece2 tester = new Piece2(Color2.RED, 4, 5);
        assertFalse(tester.isKING());
        tester.promote();
        assertTrue(tester.isKING());
    }

    @Test
    public void testIsKING() {
        Piece2 tester = new Piece2(Color2.RED, 4, 5);
        assertFalse(tester.isKING());
        tester.promote();
        assertTrue(tester.isKING());
    }

    @Test
    public void testGetColor() {
        Piece2 tester = new Piece2(Color2.RED, 4, 5);
        assertEquals(Color2.RED, tester.getColor());

        tester = new Piece2(Color2.WHITE, 4, 5);
        assertEquals(Color2.WHITE, tester.getColor());

        //keineahnung
        tester = new Piece2(Color2.EMPTY, 0,0);
        assertEquals(Color2.EMPTY, tester.getColor());

        //keineahnung
        tester = new Piece2(Color2.OUTOFBOUNDS, 9, 9);
        assertEquals(Color2.OUTOFBOUNDS, tester.getColor());
    }

    @Test
    public void testIsRED() {
        Piece2 tester = new Piece2(Color2.RED, 4, 5);
        assertTrue(tester.isRED());

        tester = new Piece2(Color2.WHITE, 4, 5);
        assertFalse(tester.isRED());

        tester = new Piece2(Color2.EMPTY, 4, 5);
        assertFalse(tester.isRED());
    }

    @Test
    public void testIsWHITE() {
        Piece2 tester = new Piece2(Color2.WHITE, 4, 5);
        assertTrue(tester.isWHITE());

        tester = new Piece2(Color2.RED, 4, 5);
        assertFalse(tester.isWHITE());

        tester = new Piece2(Color2.EMPTY, 4, 5);
        assertFalse(tester.isWHITE());
    }

    @Test
    public void testIsEMPTY() {
        Piece2 tester = new Piece2(Color2.EMPTY, 0, 0);
        assertTrue(tester.isEMPTY());

        tester = new Piece2(Color2.RED, 4, 5);
        assertFalse(tester.isEMPTY());

        tester = new Piece2(Color2.WHITE, 4, 5);
        assertFalse(tester.isEMPTY());
    }

    @Test
    public void testShowRepresentation() {
        Piece2 tester = new Piece2(Color2.RED, 0, 0);
        assertEquals("R_P", tester.showRepresentation());
        tester.promote();
        assertEquals("R_K", tester.showRepresentation());

        tester = new Piece2(Color2.WHITE, 0, 0);
        assertEquals("W_P", tester.showRepresentation());
        tester.promote();
        assertEquals("W_K", tester.showRepresentation());

        tester = new Piece2(Color2.EMPTY, 0, 0);
        assertEquals("   ", tester.showRepresentation());

        tester = new Piece2(Color2.OUTOFBOUNDS, 9, 9);
        assertEquals("-1", tester.showRepresentation());
    }

    @Test
    public void testUpdateColor() {
        Piece2 tester = new Piece2(Color2.RED, 0, 0);
        assertTrue(tester.isRED());
        tester.updateColor(Color2.WHITE, false);
        assertFalse(tester.isRED());
        assertTrue(tester.isWHITE());
        assertFalse(tester.isKING());

        tester = new Piece2(Color2.RED, 0, 0);
        assertTrue(tester.isRED());
        tester.updateColor(Color2.WHITE, true);
        assertFalse(tester.isRED());
        assertTrue(tester.isWHITE());
        assertTrue(tester.isKING());

        tester = new Piece2(Color2.RED, 0, 0);
        tester.promote();
        assertTrue(tester.isRED());
        tester.updateColor(Color2.WHITE, false);
        assertFalse(tester.isRED());
        assertTrue(tester.isWHITE());
        assertFalse(tester.isKING());
    }

    @Test
    public void testSetBlock() {
    }

    @Test
    public void testIsBlocked() {
    }

    @Test
    public void testSetCanJump() {
    }

    @Test
    public void testGetcanJump() {
    }
}
