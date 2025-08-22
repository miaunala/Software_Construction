import com.sun.xml.internal.ws.policy.privateutil.LocalizationMessages;
import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;

public class Board2Test extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testGetObserver() {

    }

    @Test
    public void testPiecesCount() {
        Board2 tester = new Board2(new ScoreSubject());
        int[] expected = {0,0};
        Assert.assertArrayEquals(expected, tester.piecesCount());
        tester.updateBoard();
        expected = new int[]{12, 12};
        Assert.assertArrayEquals(expected, tester.piecesCount());
    }
    @Test
    public void testUpdateBoard() {
        Board2 tester = new Board2(new ScoreSubject());
        tester.updateBoard();
        int[] expected = {12, 12};
        assertEquals(expected[0], tester.redpieces);
        assertEquals(expected[1], tester.whitepieces);
    }


    @Test
    public void testShowScore() {
    }

    @Test
    public void testGetPiece() {
        Board2 tester = new Board2(new ScoreSubject());
        tester.updateBoard();
        assertEquals(Color2.OUTOFBOUNDS, tester.getPiece(9,1).getColor());


        assertEquals(Color2.EMPTY, tester.getPiece(1,1).getColor());

        assertEquals(Color2.RED, tester.getPiece(1,2).getColor());

        assertEquals(Color2.WHITE, tester.getPiece(7,0).getColor());

    }

    @Test
    public void testPrintBoard() {
        Board2 tester = new Board2(new ScoreSubject());
        String expected = "      a    b    c    d    e    f    g    h\n" +
                "  +------------------------------------------+\n" +
                "8 | [   ][R_P][   ][R_P][   ][R_P][   ][R_P] | 8\n" +
                "7 | [R_P][   ][R_P][   ][R_P][   ][R_P][   ] | 7\n" +
                "6 | [   ][R_P][   ][R_P][   ][R_P][   ][R_P] | 6\n" +
                "5 | [   ][   ][   ][   ][   ][   ][   ][   ] | 5\n" +
                "4 | [   ][   ][   ][   ][   ][   ][   ][   ] | 4\n" +
                "3 | [W_P][   ][W_P][   ][W_P][   ][W_P][   ] | 3\n" +
                "2 | [   ][W_P][   ][W_P][   ][W_P][   ][W_P] | 2\n" +
                "1 | [W_P][   ][W_P][   ][W_P][   ][W_P][   ] | 1\n" +
                "  +------------------------------------------+\n" +
                "      a    b    c    d    e    f    g    h";
        assertEquals(expected, tester.printBoard());
    }

    @Test
    public void testIncrementTotalCanJump() {
        Board2 tester = new Board2(new ScoreSubject());
        tester.incrementTotalCanJump(Color2.RED);
        assertEquals(1, tester.totalCanJumpR);
        tester.incrementTotalCanJump(Color2.WHITE);
        assertEquals(1, tester.totalCanJumpW);

    }

    @Test
    public void testResetJumpCounts() {
        Board2 tester = new Board2(new ScoreSubject());
        tester.incrementTotalCanJump(Color2.RED);
        tester.incrementTotalCanJump(Color2.RED);
        tester.incrementTotalCanJump(Color2.WHITE);
        tester.incrementTotalCanJump(Color2.WHITE);
        tester.resetJumpCounts();
        assertEquals(0, tester.totalCanJumpR);
        assertEquals(0, tester.totalCanJumpW);
    }

    @Test
    public void testGetJumpCountR() {
        Board2 tester = new Board2(new ScoreSubject());
        tester.getJumpCountR();
        assertEquals(0, tester.totalCanJumpR);
    }

    @Test
    public void testGetJumpCountW() {
        Board2 tester = new Board2(new ScoreSubject());
        tester.getJumpCountW();
        assertEquals(0, tester.totalCanJumpW);
    }

    @Test
    public void testIsSpecialRule() {

    }

    @Test
    public void testDeactivateSpecialRule() {
    }

    @Test
    public void testClearTerminal() {
    }
}