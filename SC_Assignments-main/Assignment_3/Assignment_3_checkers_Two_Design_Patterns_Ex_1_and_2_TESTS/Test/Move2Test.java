import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;
import sun.rmi.runtime.NewThreadAction;

import java.awt.*;

public class Move2Test extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testMainValidationMethod() {
        Board2 tester = new Board2(new ScoreSubject());
        String pos_scan = new String();
        boolean result = Move2.mainValidationMethod(pos_scan, true, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "a2xb3";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertTrue(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "g2xb3";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "a2gb3";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "2agb3";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "2axab3";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "a2xb3";
        result = Move2.mainValidationMethod(pos_scan, true, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "a2xa2";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "a2xb2";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        pos_scan = "a2xa3";
        result = Move2.mainValidationMethod(pos_scan, false, tester);
        assertFalse(result);
    }

    @Test
    public void testIsDirectionPositive() {
        Point old_pos = new Point(3,3);
        Point new_pos = new Point(4,4);
        Boolean result = Move2.isDirectionPositive(old_pos, new_pos);
        assertTrue(result);

        old_pos = new Point(4,4);
        new_pos = new Point(3,3);
        result = Move2.isDirectionPositive(old_pos, new_pos);
        assertFalse(result);
    }

    @Test
    public void testIsDiagonal() {
        Point old_pos = new Point(3,3);
        Point new_pos = new Point(4,4);
        Boolean result = Move2.isDiagonal(old_pos, new_pos);
        assertTrue(result);

        old_pos = new Point(3,4);
        new_pos = new Point(3,3);
        result = Move2.isDiagonal(old_pos, new_pos);
        assertFalse(result);
    }

    @Test
    public void testGetDistance() {
        Point old_pos = new Point(3,3);
        Point new_pos = new Point(4,4);
        assertEquals(1.41, Move2.getDistance(old_pos, new_pos));

    }

    @Test
    public void testGetAngle() {
        Point old_pos = new Point(3, 3);
        Point new_pos = new Point(4, 4);
        assertEquals(45.0, Move2.getAngle(old_pos, new_pos));
    }

    @Test
    public void testGetMidPoint() {
        Point old_pos = new Point(3,3);
        Point new_pos = new Point(4,4);
        Point actual = new Point(3, 3);
        assertEquals(actual.x, Move2.getMidPoint(old_pos, new_pos).x);
        assertEquals(actual.y, Move2.getMidPoint(old_pos, new_pos).y);
    }

    @Test
    public void testValidateInputFormat() {
        assertEquals("invalid", Move2.validateInputFormat("g3xh29")[0]);
        assertEquals("invalid", Move2.validateInputFormat("a5gc3")[0]);
        assertEquals("invalid", Move2.validateInputFormat("95xc3")[0]);
        assertEquals("invalid", Move2.validateInputFormat("5ax3c")[0]);
        Assert.assertArrayEquals(new String[]{"a5","c3"} , Move2.validateInputFormat("a5xc3"));
    }

    @Test
    public void testInputParser() {
        String puff = "a2xb2";
        Point[] actual = {new Point(6, 0), new Point(6, 1)};
        Assert.assertArrayEquals(actual, Move2.inputParser(puff));
    }

    @Test
    public void testGetInputCoords() {
        String puff = "a2";
        Point actual = new Point(6, 0);
        assertEquals(actual.x, Move2.getInputCoords(puff).x);
        assertEquals(actual.y, Move2.getInputCoords(puff).y);
    }

    @Test
    public void testMakeMove() {

        Point old_pos = new Point(3,3);
        Point new_pos = new Point(4,4);
        Board2 tester = new Board2(new ScoreSubject());
        boolean mau = true;
        Move2.makeMove(old_pos, new_pos, tester, mau);
        assertEquals(Color2.EMPTY, tester.getPiece(3, 3).getColor());

        old_pos = new Point(6, 6);
        new_pos = new Point(7,7);
        tester = new Board2(new ScoreSubject());
        mau = true;
        Move2.makeMove(old_pos, new_pos, tester, mau);
        assertEquals(Color2.EMPTY, tester.getPiece(6, 6).getColor());
        assertTrue(tester.getPiece(7,7).isKING());
    }

    @Test
    public void testMultipleJump() {
        Point current_pos = new Point(3,3);
        Board2 tester = new Board2(new ScoreSubject());
        boolean result = Move2.multipleJump(current_pos, tester, Color2.RED, true, false);
        assertFalse(result);
    }

    @Test
    public void testMakeJump() {

        Point old_pos = new Point(3, 3);
        Point new_pos = new Point(4, 4);
        Board2 tester = new Board2(new ScoreSubject());
        Move2.makeJump(old_pos, new_pos, tester, Color2.RED, true, true);

        assertEquals(Color2.EMPTY, tester.getPiece(3, 3).getColor());
        assertEquals(Color2.RED, tester.getPiece(4, 4).getColor());
        assertTrue(tester.getPiece(4, 4).isKING());
    }

    @Test
    public void testJumpOverSimpleMove() {
        Board2 tester = new Board2(new ScoreSubject());
        Point current_pos = new Point(2,0);
        boolean result = Move2.JumpOverSimpleMove(tester, current_pos, true);
        assertFalse(result);
    }
}