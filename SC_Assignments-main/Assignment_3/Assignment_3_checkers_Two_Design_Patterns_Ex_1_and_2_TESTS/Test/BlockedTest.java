import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;

import java.awt.*;

public class BlockedTest extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testGetNeightborsColor() {

        Board2 tester = new Board2(new ScoreSubject());
        tester.updateBoard();
        Point current_pos = new Point(0, 0);
        boolean direction = false;
        Color2[] expected = {Color2.OUTOFBOUNDS, Color2.OUTOFBOUNDS, Color2.OUTOFBOUNDS, Color2.OUTOFBOUNDS};
        Assert.assertArrayEquals(expected, Blocked.getNeightborsColor(tester, current_pos , direction));

        tester = new Board2(new ScoreSubject());
        tester.updateBoard();
        current_pos = new Point(2,3);
        direction = false;
        Color2[] expected2 = {Color2.RED, Color2.RED, Color2.RED, Color2.RED};
        Assert.assertArrayEquals(expected2, Blocked.getNeightborsColor(tester, current_pos, direction));

    }

    @Test
    public void testIsPieceIsBlocked() {
        Point current_pos = new Point(2,1);
        Board2 board = new Board2(new ScoreSubject());
        boolean result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertTrue(result);

        current_pos = new Point(5, 5);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertFalse(result);

        current_pos = new Point(2, 1);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(2, 1).promote();
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertFalse(result);

        current_pos = new Point(2, 1);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(2, 1).updateColor(Color2.EMPTY, false);
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertFalse(result);

        current_pos = new Point(2, 0);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(2,0).promote();
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertFalse(result);

        current_pos = new Point(7, 7);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(7,7).promote();
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertFalse(result);

        current_pos = new Point(6, 6);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(6,6).promote();
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertFalse(result);

        current_pos = new Point(0, 4);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(0,4).promote();
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertFalse(result);

        current_pos = new Point(0, 4);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertTrue(result);

        current_pos = new Point(2, 1);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        board.getPiece(2, 1).updateColor(Color2.EMPTY, false);
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertFalse(result);

        board = new Board2(new ScoreSubject());
        board.getPiece(4, 7).updateColor(Color2.RED, false); // Piece 1
        board.getPiece(6, 7).updateColor(Color2.RED, false); // Piece 2
        board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 3
        board.getPiece(5, 4).updateColor(Color2.RED, false); // Piece 4
        board.getPiece(4, 3).updateColor(Color2.RED, false); // Piece 5
        board.getPiece(6,3).updateColor(Color2.RED, false); // Piece 6
        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
        board.getPiece(5, 2).updateColor(Color2.RED, false); // Piece 8
        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
        board.getPiece(6,1 ).updateColor(Color2.RED, false); // Piece 11
        board.getPiece(5,0).updateColor(Color2.RED, false); // Piece 12

        board.getPiece(1, 0).updateColor(Color2.WHITE, false); // Piece 1
        board.getPiece(3, 0).updateColor(Color2.WHITE, false); // Piece 2
        board.getPiece(2, 1).updateColor(Color2.WHITE, false); // Piece 3
        board.getPiece(1, 2).updateColor(Color2.WHITE, false); // Piece 4
        board.getPiece(2, 3).updateColor(Color2.WHITE, false); // Piece 5
        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6
        board.getPiece(3, 4).updateColor(Color2.WHITE, false); // Piece 7
        board.getPiece(2, 5).updateColor(Color2.WHITE, false); // Piece 8
        board.getPiece(4, 5).updateColor(Color2.WHITE, false); // Piece 9
        board.getPiece(3, 6).updateColor(Color2.WHITE, false); // Piece 10
        board.getPiece(2, 7).updateColor(Color2.WHITE, false); // Piece 11
        board.updateBoard();

        current_pos = new Point(5, 4);
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertTrue(result);

        current_pos = new Point(3, 6);
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertTrue(result);

        board = new Board2(new ScoreSubject());
        board.getPiece(4, 7).updateColor(Color2.RED, true); // Piece 1
        board.getPiece(6, 7).updateColor(Color2.RED, true); // Piece 2
        board.getPiece(5, 6).updateColor(Color2.RED, true); // Piece 3
        board.getPiece(5, 4).updateColor(Color2.RED, true); // Piece 4
        board.getPiece(4, 3).updateColor(Color2.RED, true); // Piece 5
        board.getPiece(6,3).updateColor(Color2.RED, true); // Piece 6
        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
        board.getPiece(5, 2).updateColor(Color2.RED, true); // Piece 8
        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
        board.getPiece(6,1 ).updateColor(Color2.RED, false); // Piece 11
        board.getPiece(5,0).updateColor(Color2.RED, false); // Piece 12

        board.getPiece(1, 0).updateColor(Color2.WHITE, true); // Piece 1
        board.getPiece(3, 0).updateColor(Color2.WHITE, true); // Piece 2
        board.getPiece(2, 1).updateColor(Color2.WHITE, true); // Piece 3
        board.getPiece(1, 2).updateColor(Color2.WHITE, true); // Piece 4
        board.getPiece(2, 3).updateColor(Color2.WHITE, true); // Piece 5
        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6
        board.getPiece(3, 4).updateColor(Color2.WHITE, true); // Piece 7
        board.getPiece(2, 5).updateColor(Color2.WHITE, false); // Piece 8
        board.getPiece(4, 5).updateColor(Color2.WHITE, true); // Piece 9
        board.getPiece(3, 6).updateColor(Color2.WHITE, true); // Piece 10
        board.getPiece(2, 7).updateColor(Color2.WHITE, false); // Piece 11
        board.updateBoard();

        current_pos = new Point(5, 4);
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertTrue(result);

        current_pos = new Point(4, 5);
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertTrue(result);


        board = new Board2(new ScoreSubject());
        board.getPiece(4, 7).updateColor(Color2.RED, true); // Piece 1
        board.getPiece(6, 7).updateColor(Color2.RED, true); // Piece 2
        board.getPiece(5, 6).updateColor(Color2.RED, true); // Piece 3
        board.getPiece(5, 4).updateColor(Color2.RED, true); // Piece 4
        board.getPiece(4, 3).updateColor(Color2.RED, true); // Piece 5
        board.getPiece(6,3).updateColor(Color2.RED, true); // Piece 6
        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
        board.getPiece(5, 2).updateColor(Color2.RED, true); // Piece 8
        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
        board.getPiece(6,1 ).updateColor(Color2.RED, false); // Piece 11
        board.getPiece(5,0).updateColor(Color2.RED, false); // Piece 12

        board.getPiece(1, 0).updateColor(Color2.WHITE, true); // Piece 1
        board.getPiece(3, 0).updateColor(Color2.WHITE, true); // Piece 2
        board.getPiece(2, 1).updateColor(Color2.WHITE, true); // Piece 3
        board.getPiece(1, 2).updateColor(Color2.WHITE, true); // Piece 4
        board.getPiece(2, 3).updateColor(Color2.WHITE, true); // Piece 5
        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6
        board.getPiece(3, 4).updateColor(Color2.WHITE, true); // Piece 7
        board.getPiece(2, 5).updateColor(Color2.WHITE, false); // Piece 8
        board.getPiece(4, 5).updateColor(Color2.WHITE, true); // Piece 9
        board.getPiece(3, 6).updateColor(Color2.WHITE, true); // Piece 10
        board.getPiece(2, 7).updateColor(Color2.WHITE, false); // Piece 11
        board.updateBoard();


        current_pos = new Point(4, 2);
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertFalse(result);

        current_pos = new Point(5,4);
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertTrue(result);

        current_pos = new Point(2,3);
        result = Blocked.isPieceIsBlocked(board, current_pos, true);
        assertTrue(result);

        current_pos = new Point(2,3);
        result = Blocked.isPieceIsBlocked(board, current_pos, false);
        assertTrue(result);

    }

    @Test
    public void testUpdateBoard() {

        Board2 tester = new Board2(new ScoreSubject());
        tester.updateBoard();
        int[] expected = {12, 12};
        assertEquals(expected[0], tester.redpieces);
        assertEquals(expected[1], tester.whitepieces);

        tester = new Board2(new ScoreSubject());
        int[] fin = {0, 0};
        assertEquals(fin[0], tester.redpieces);
        assertEquals(fin[1], tester.whitepieces);
    }
}














