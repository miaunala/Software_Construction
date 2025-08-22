import java.awt.Point;

public class Board2 {

	Piece2[][] board;

    Piece2 piece;

	int totalCanJumpR;
	int totalCanJumpW;
	int redpieces;
	int whitepieces;
	Observer scoreSubcriber;


	// To ensure it will execute only once
	// For the new Rule:
	int specialRule = 1;

	Observer getObserver(){
		return scoreSubcriber;
	}

    public Board2(Subject scorePublisher) {
		
		this.scoreSubcriber = new ScoreObserver(scorePublisher);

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
	
	public int[] piecesCount() {
		int[] piecescount = {redpieces, whitepieces};
		return piecescount;
	}

	public void updateBoard() {
		
		int redpieces = 0;
		int whitepieces = 0;
		
		resetJumpCounts();

		for (int row = 0; row < 8; row++) {
			for (int colum = 0; colum < 8; colum++) {
				
				if (getPiece(row, colum).isRED()) {
					redpieces++;
				} else if (getPiece(row, colum).isWHITE()) {
					whitepieces++;
				}

				Piece2 piece = getPiece(row, colum);
				boolean isPieceRed = piece.isRED();
				
				if (!piece.isEMPTY()) {
					boolean canJump = Move2.JumpOverSimpleMove(this, new Point(row, colum), isPieceRed);
					piece.setCanJump(canJump);
					Color2 color = piece.getColor();
					if (canJump) {
						// System.out.println(color + ": " + row + " " + colum);
						incrementTotalCanJump(color);
					}
					boolean isBlocked = Blocked.isPieceIsBlocked(this, new Point(row, colum), isPieceRed);
					getPiece(row, colum).setBlock(isBlocked);
				}
			}
		}
		this.redpieces = redpieces;
		this.whitepieces = whitepieces;
	}


	public void showScore(Board2 board, Subject scorePublisher) {
		System.out.println(String.format("\nRed pieces: %s | White pieces: %s\n", redpieces, whitepieces));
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

	public String printBoard() {

		String output = new String();
		System.out.println("      a    b    c    d    e    f    g    h");
		output += "      a    b    c    d    e    f    g    h\n";
		System.out.println("  +------------------------------------------+");
		output +="  +------------------------------------------+\n";

		for (int row=0; row < 8; row++){

			System.out.print(8 - row + " | "); // Prints left numbers
			output += 8 - row + " | ";
			for (int colum = 0; colum < 8; colum++){

				System.out.print("[" + board[row][colum].showRepresentation() + "]");
				output += "[" + board[row][colum].showRepresentation() + "]";

			}

			System.out.print(" | " + (8 - row) + "\n"); // Prints right numbers
			output += " | " + (8 - row) + "\n";
		}

		System.out.println("  +------------------------------------------+");
		output += "  +------------------------------------------+\n";
		System.out.println("      a    b    c    d    e    f    g    h");
		output += "      a    b    c    d    e    f    g    h";
		return output;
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
