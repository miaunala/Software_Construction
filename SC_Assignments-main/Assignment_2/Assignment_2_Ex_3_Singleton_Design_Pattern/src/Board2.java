
import java.util.Objects;

// public class Board2 {
public final class Board2 {

	Piece2[][] board;

    Piece2 piece;

	int totalCanJumpR;
	int totalCanJumpW;


	// To ensure it will execute only once
	// For the new Rule:
	int specialRule = 1;


	// Ways to initialize our instance variable
	// ----------------------------------------
	// private static Board2 _instance = null;
	// private static Board2 _instance;
	private static volatile Board2 _instance = null;


    private Board2() {


		// Creates an 8x8 2d array of type Piece2
		board = new Piece2[8][8];


		// Initialize the 8x8 2d array with Piece2 objects in the default positions
		// ------------------------------------------------------------------------
		for (int row=0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){


				board[row][colum] = new Piece2(Color2.EMPTY, row, colum);


				if (row <= 2 && (row + colum) % 2 != 0){

					board[row][colum] = new Piece2(Color2.RED, row, colum);

				}

				if (row >= 5 && (row + colum) % 2 != 0){

					board[row][colum] = new Piece2(Color2.WHITE, row, colum);
				}
			}
		}
    }

	// Ways to initialize our instance method
	// --------------------------------------


	// [Method_1]
	//
	// public static Board2 getInstance() {

	// 	if (_instance == null) {

	// 		_instance = new Board2();
	// 	}

	// 	return _instance;
	//
	// }


	// [Method_2]
	//
	// It will make the null validation twice.
	// The first check will be a simple null validation,
	// the second one will be inside synchronized block.
	public static Board2 getInstance() {

		if (Objects.isNull(_instance)) {
			synchronized (Board2.class) {

				if (Objects.isNull(_instance)) {
					_instance = new Board2();
				}
			}
		}

		return _instance;
	}

	// -------------------------------------------------------------------------------

	public Piece2 getPiece(int row, int colum) {

		if (row > 7 || row < 0 || colum > 7 || colum < 0) {

			// For testing uncomment it:
			// System.out.println("Warning: OutOfBounds");
			return new Piece2(Color2.OUTOFBOUNDS, row, colum);
		}

		return board[row][colum];

	}

	// -------------------------------------------------------------------------------

	public void printBoard() {


		System.out.println("      a    b    c    d    e    f    g    h");
		System.out.println("  +------------------------------------------+");

		for (int row=0; row < 8; row++){

			System.out.print(8 - row + " | "); // Prints left numbers

			for (int colum = 0; colum < 8; colum++){

				System.out.print("[" + board[row][colum].showRepresentation() + "]");

			}

			System.out.print(" | " + (8 - row) + "\n"); // Prints right numbers
		}

		System.out.println("  +------------------------------------------+");
		System.out.println("      a    b    c    d    e    f    g    h");
	}


	// -------------------------------------------------------------------------------

	public void incrementTotalCanJump(Color2 color) {

		if (color == Color2.RED) {

			totalCanJumpR++;

		}

		if (color == Color2.WHITE) {

			totalCanJumpW++;

		}

	}

	// -------------------------------------------------------------------------------

	public void resetJumpCounts() {

		totalCanJumpR = 0;
		totalCanJumpW = 0;

	}

	// -------------------------------------------------------------------------------

	public int getJumpCountR () {

		return totalCanJumpR;

	}

	public int getJumpCountW () {

		return totalCanJumpW;
	}

	// -------------------------------------------------------------------------------

	// To make the new rule activate once and then deactivate it
	public int isSpecialRule() {

		return specialRule;
	}

	public void deactivateSpecialRule() {

		this.specialRule = 0;
	}


	// -------------------------------------------------------------------------------

	// Clear the terminal before printing the board
	// --------------------------------------------
	public static void clearTerminal() {
		System.out.print("\033[H\033[2J");
		System.out.flush();

	}

	// ------------------------------------------------------------------------------------

}
