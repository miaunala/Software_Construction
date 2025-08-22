import junit.framework.TestCase;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class GameWon2Test extends TestCase {

    @Before
    public void setUp() throws Exception {
        super.setUp();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testCountPieces() {
        Board2 tester = new Board2(new ScoreSubject());
        int[] expected = {12, 12};
        Assert.assertArrayEquals(expected, GameWon2.countPieces(tester));
        tester.updateBoard();
        expected = new int[]{12, 12};
        Assert.assertArrayEquals(expected, GameWon2.countPieces(tester));
    }

    @Test
    public void testShowScore() {
        //Board2 tester = new Board2(new ScoreSubject());


    }

    @Test
    public void testGameEnd() {
        Board2 tester = new Board2(new ScoreSubject());
        boolean result = GameWon2.gameEnd(tester);
        assertFalse(result);

        tester = new Board2(new ScoreSubject());
        result = GameWon2.allBlockedGameEnd(tester);
        assertFalse(result);


        tester = new Board2(new ScoreSubject());
//        board.getPiece(4, 7).updateColor(Color2.RED, false); // Piece 1
//        board.getPiece(6, 7).updateColor(Color2.RED, false); // Piece 2
//        board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 3
//        board.getPiece(5, 4).updateColor(Color2.RED, false); // Piece 4
//        board.getPiece(4, 3).updateColor(Color2.RED, false); // Piece 5
//        board.getPiece(6,3).updateColor(Color2.RED, false); // Piece 6
//        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
//        board.getPiece(5, 2).updateColor(Color2.RED, false); // Piece 8
//        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
//        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
//        board.getPiece(6,1 ).updateColor(Color2.RED, false); // Piece 11
        tester.getPiece(5,0).updateColor(Color2.RED, false); // Piece 12

//        board.getPiece(1, 0).updateColor(Color2.WHITE, false); // Piece 1
//        board.getPiece(3, 0).updateColor(Color2.WHITE, false); // Piece 2
//        board.getPiece(2, 1).updateColor(Color2.WHITE, false); // Piece 3
//        board.getPiece(1, 2).updateColor(Color2.WHITE, false); // Piece 4
//        board.getPiece(2, 3).updateColor(Color2.WHITE, false); // Piece 5
//        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6
//        board.getPiece(3, 4).updateColor(Color2.WHITE, false); // Piece 7
//        board.getPiece(2, 5).updateColor(Color2.WHITE, false); // Piece 8
//        board.getPiece(4, 5).updateColor(Color2.WHITE, false); // Piece 9
//        board.getPiece(3, 6).updateColor(Color2.WHITE, false); // Piece 10
//        board.getPiece(2, 7).updateColor(Color2.WHITE, false); // Piece 11
//        board.updateBoard();

        result = GameWon2.gameEnd(tester);
        assertFalse(result);



        tester = new Board2(new ScoreSubject());
//        board.getPiece(4, 7).updateColor(Color2.RED, false); // Piece 1
//        board.getPiece(6, 7).updateColor(Color2.RED, false); // Piece 2
//        board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 3
//        board.getPiece(5, 4).updateColor(Color2.RED, false); // Piece 4
//        board.getPiece(4, 3).updateColor(Color2.RED, false); // Piece 5
//        board.getPiece(6,3).updateColor(Color2.RED, false); // Piece 6
//        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
//        board.getPiece(5, 2).updateColor(Color2.RED, false); // Piece 8
//        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
//        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
//        board.getPiece(6,1 ).updateColor(Color2.RED, false); // Piece 11
//        tester.getPiece(5,0).updateColor(Color2.RED, false); // Piece 12

        tester.getPiece(1, 0).updateColor(Color2.WHITE, false); // Piece 1
//        board.getPiece(3, 0).updateColor(Color2.WHITE, false); // Piece 2
//        board.getPiece(2, 1).updateColor(Color2.WHITE, false); // Piece 3
//        board.getPiece(1, 2).updateColor(Color2.WHITE, false); // Piece 4
//        board.getPiece(2, 3).updateColor(Color2.WHITE, false); // Piece 5
//        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6
//        board.getPiece(3, 4).updateColor(Color2.WHITE, false); // Piece 7
//        board.getPiece(2, 5).updateColor(Color2.WHITE, false); // Piece 8
//        board.getPiece(4, 5).updateColor(Color2.WHITE, false); // Piece 9
//        board.getPiece(3, 6).updateColor(Color2.WHITE, false); // Piece 10
//        board.getPiece(2, 7).updateColor(Color2.WHITE, false); // Piece 11
//        board.updateBoard();

        result = GameWon2.gameEnd(tester);
        assertFalse(result);


        tester = new Board2(new ScoreSubject());
//        board.getPiece(4, 7).updateColor(Color2.RED, false); // Piece 1
//        board.getPiece(6, 7).updateColor(Color2.RED, false); // Piece 2
//        board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 3
//        board.getPiece(5, 4).updateColor(Color2.RED, false); // Piece 4
//        board.getPiece(4, 3).updateColor(Color2.RED, false); // Piece 5
//        board.getPiece(6,3).updateColor(Color2.RED, false); // Piece 6
//        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
//        board.getPiece(5, 2).updateColor(Color2.RED, false); // Piece 8
//        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
//        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
//        board.getPiece(6,1 ).updateColor(Color2.RED, false); // Piece 11
//        tester.getPiece(5,0).updateColor(Color2.RED, false); // Piece 12

//        tester.getPiece(1, 0).updateColor(Color2.WHITE, false); // Piece 1
//        board.getPiece(3, 0).updateColor(Color2.WHITE, false); // Piece 2
//        board.getPiece(2, 1).updateColor(Color2.WHITE, false); // Piece 3
//        board.getPiece(1, 2).updateColor(Color2.WHITE, false); // Piece 4
//        board.getPiece(2, 3).updateColor(Color2.WHITE, false); // Piece 5
//        board.getPiece(1, 4).updateColor(Color2.WHITE, false); // Piece 6
//        board.getPiece(3, 4).updateColor(Color2.WHITE, false); // Piece 7
//        board.getPiece(2, 5).updateColor(Color2.WHITE, false); // Piece 8
//        board.getPiece(4, 5).updateColor(Color2.WHITE, false); // Piece 9
//        board.getPiece(3, 6).updateColor(Color2.WHITE, false); // Piece 10
//        board.getPiece(2, 7).updateColor(Color2.WHITE, false); // Piece 11
//        board.updateBoard();

        result = GameWon2.gameEnd(tester);
        assertFalse(result);

    }

    @Test
    public void testAllBlockedGameEnd() {
        Board2 board = new Board2(new ScoreSubject());
        boolean result = GameWon2.allBlockedGameEnd(board);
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

        result = GameWon2.allBlockedGameEnd(board);
        assertTrue(result);



        board = new Board2(new ScoreSubject());
        board.getPiece(4, 7).updateColor(Color2.RED, false); // Piece 1
        //board.getPiece(6, 7).updateColor(Color2.RED, false); // Piece 2
        board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 3
        board.getPiece(5, 4).updateColor(Color2.RED, false); // Piece 4
        board.getPiece(4, 3).updateColor(Color2.RED, false); // Piece 5
        board.getPiece(6, 3).updateColor(Color2.RED, false); // Piece 6
        board.getPiece(7, 2).updateColor(Color2.RED, false); // Piece 7
        board.getPiece(5, 2).updateColor(Color2.RED, false); // Piece 8
        board.getPiece(3, 2).updateColor(Color2.RED, false); // Piece 9
        board.getPiece(4, 1).updateColor(Color2.RED, false); // Piece 10
        board.getPiece(6, 1).updateColor(Color2.RED, false); // Piece 11
        board.getPiece(5, 0).updateColor(Color2.RED, false); // Piece 12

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

        result = GameWon2.allBlockedGameEnd(board);
        assertFalse(result);





    }
}