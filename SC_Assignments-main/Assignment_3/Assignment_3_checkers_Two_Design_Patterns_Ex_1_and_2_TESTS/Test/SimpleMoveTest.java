import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.awt.*;


public class        SimpleMoveTest extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testIsValidSimpleMove() {
        Point old_pos = new Point(4,4);
        Point new_pos = new Point(3,3);
        Board2  board = new Board2(new ScoreSubject());
        boolean result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, false, false);
        assertTrue(result);

        old_pos = new Point(3,4);
        new_pos = new Point(3,3);
        board = new Board2(new ScoreSubject());
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, false, false);
        assertEquals(false, result);

        old_pos = new Point(3,3);
        new_pos = new Point(3,3);
        board = new Board2(new ScoreSubject());
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, true);
        assertEquals(false, result);

        old_pos = new Point(3,3);
        new_pos = new Point(3,3);
        board = new Board2(new ScoreSubject());
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, false, true);
        assertEquals(false, result);

        old_pos = new Point(8,8);
        new_pos = new Point(5,5);
        board = new Board2(new ScoreSubject());
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, false);
        assertEquals(false, result);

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

        old_pos = new Point(6,3);
        new_pos = new Point(5,4);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, false);
        assertFalse(result);
        new_pos = new Point(5,2);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, false);
        assertFalse(result);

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

        old_pos = new Point(6,3);
        new_pos = new Point(5,4);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, true);
        assertFalse(result);

        old_pos = new Point(3, 4);
        new_pos = new Point(2,3);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, true);
        assertFalse(result);

        old_pos = new Point(2,1);
        new_pos = new Point(3,0);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, false, true);
        assertFalse(result);

        board = new Board2(new ScoreSubject());
        board.getPiece(4, 7).updateColor(Color2.RED, false); // Piece 1
        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 2
        board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 3
        board.getPiece(5, 4).updateColor(Color2.RED, false); // Piece 4
        board.getPiece(4, 4).updateColor(Color2.RED, false); // Piece 5

        board.getPiece(1, 0).updateColor(Color2.WHITE, false); // Piece 1
        board.getPiece(4, 1).updateColor(Color2.WHITE, false); // Piece 2
        board.getPiece(2, 1).updateColor(Color2.WHITE, false); // Piece 3
        board.getPiece(1, 2).updateColor(Color2.WHITE, false); // Piece 4

        old_pos = new Point(4,4);
        new_pos = new Point(5,5);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, true, false);
        assertTrue(result);
        old_pos = new Point(4,1);
        new_pos = new Point(2,3);
        result = SimpleMove.isValidSimpleMove(old_pos, new_pos, board, false, false);
        assertFalse(result);
    }
}