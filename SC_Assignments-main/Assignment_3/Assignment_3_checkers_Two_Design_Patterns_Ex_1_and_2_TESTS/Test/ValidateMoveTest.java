import junit.framework.TestCase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.awt.*;

public class ValidateMoveTest extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testValidMove() {
        Point old_pos = new Point(6, 4);
        Point new_pos = new Point(5, 5);
        Board2 board = new Board2(new ScoreSubject());
        board.updateBoard();
        boolean result = ValidateMove.validMove(old_pos, new_pos, board, false, false);
        assertTrue(result);


        old_pos = new Point(4,5);
        new_pos = new Point(3,4);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, false, false);
        assertTrue(result);


        old_pos = new Point(3,3);
        new_pos = new Point(4,4);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, true, false);
        assertFalse(result);


        old_pos = new Point(3,3);
        new_pos = new Point(4,3);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, false, false);
        assertFalse(result);

        old_pos = new Point(1,0);
        new_pos = new Point(2,1);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, true, false);
        assertFalse(result);

        old_pos = new Point(2,3);
        new_pos = new Point(2,3);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, true, false);
        assertFalse(result);

        old_pos = new Point(1,1);
        new_pos = new Point(1,2);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, false, false);
        assertFalse(result);

        old_pos = new Point(6,2);
        new_pos = new Point(5,2);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, false, false);
        assertFalse(result);

        old_pos = new Point(1,1);
        new_pos = new Point(6,4);
        board = new Board2(new ScoreSubject());
        board.updateBoard();
        result = ValidateMove.validMove(old_pos, new_pos, board, true, false);
        assertFalse(result);

        old_pos = new Point(1,1);
        new_pos = new Point(6,4);
        board = new Board2(new ScoreSubject());
        result = ValidateMove.validMove(old_pos, new_pos, board, true, false);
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

        old_pos = new Point(6,3);
        new_pos = new Point(5,4);
        result = ValidateMove.validMove(old_pos, new_pos, board, true, false);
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

        old_pos = new Point(2,3);
        new_pos = new Point(3,2);
        result = ValidateMove.validMove(old_pos, new_pos, board, true, true);
        assertFalse(result);

        board = new Board2(new ScoreSubject());
        board.getPiece(4, 7).updateColor(Color2.RED, true); // Piece 1
        board.getPiece(6, 7).updateColor(Color2.RED, true); // Piece
        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
        board.getPiece(5, 2).updateColor(Color2.RED, true); // Piece 8
        board.getPiece(3, 2).updateColor(Color2.RED, true); // Piece 9


        //board.getPiece(1, 0).updateColor(Color2.WHITE, true); // Piece 1
        board.getPiece(3, 0).updateColor(Color2.WHITE, true); // Piece 2
        board.getPiece(2, 1).updateColor(Color2.WHITE, true); // Piece 3
        board.getPiece(1, 2).updateColor(Color2.WHITE, true); // Piece 4
        board.getPiece(2, 3).updateColor(Color2.WHITE, true); // Piece 5
        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6

        old_pos = new Point(3,2);
        new_pos = new Point(1,0);
        result = ValidateMove.validMove(old_pos, new_pos, board, true, true);
        assertTrue(result);

    }
}