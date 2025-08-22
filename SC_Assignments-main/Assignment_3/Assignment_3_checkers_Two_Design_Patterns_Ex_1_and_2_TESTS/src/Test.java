
import java.awt.Point;


public class Test {


	public static void testGameScenarios(Board2 board) {

		// ---------------------------------------------------------------------------
		// [Board Initialization method for Testing different scenarios]
		//
		// Assign any of the 12 pawns of each player a color
		// (Color2.RED, Color2.WHITE, Color2.EMPTY) and the rest of the board will be
		// filled automatically with Empty pieces
		//
		// ---------------------------------------------------------------------------

		// [USAGE]:
		//
		// 1. You need to first modify it here before use it in the main game file

		// 2. Below the following section in our code in the RunGame2.java class
		//    you just call it as board.testGameScenarios(board);
		//
		// Create the default board
		// Board2 board = new Board2();
		//

		// ==============================================================
		// Step_1: Initializes every piece with Color2.EMPTY
		// ==============================================================

		for (int row=0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){

				board.getPiece(row, colum).updateColor(Color2.EMPTY, false);

			}
		}

		// ==============================================================
		// Step_2: You initialize which pieces you want for your scenario
		// ==============================================================

		// board.getPiece(row, colum).updateColor(Color2 color, boolean isKing);
		// row -> integer
		// colum -> integer
		// color -> (Color2.RED or Color.WHITE)
		// isKing -> (true or false)


		// Red player
		// ----------
		// [Instructions]:
		//
		// Just uncomment and assign coordinates (row, colum) and change to true if you want the piece to be King
		//
//		board.getPiece(6, 7).updateColor(Color2.RED, false); // Piece 1
//		board.getPiece(5, 6).updateColor(Color2.RED, false); // Piece 2
//		board.getPiece(4, 5).updateColor(Color2.RED, false); // Piece 3
//		board.getPiece(3, 4).updateColor(Color2.RED, false); // Piece 4
//		board.getPiece(2, 3).updateColor(Color2.RED, false); // Piece 5
//		board.getPiece(1, 2).updateColor(Color2.RED, false); // Piece 6
		// board.getPiece(row, colum).updateColor(Color2.RED, false); // Piece 7
		// board.getPiece(row, colum).updateColor(Color2.RED, false); // Piece 8
		// board.getPiece(row, colum).updateColor(Color2.RED, false); // Piece 9
		// board.getPiece(row, colum).updateColor(Color2.RED, false); // Piece 10
		// board.getPiece(row, colum).updateColor(Color2.RED, false); // Piece 11
		// board.getPiece(row, colum).updateColor(Color2.RED, false); // Piece 12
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






		// White player
		// ------------
		// [Instructions]:
		//
		// Just uncomment and assign coordinates (row, colum) and change to true if you want the piece to be King
		//
//		board.getPiece(1, 0).updateColor(Color2.WHITE, false); // Piece 1
//		board.getPiece(2, 1).updateColor(Color2.WHITE, false); // Piece 2
//		board.getPiece(3, 2).updateColor(Color2.WHITE, false); // Piece 3
//		board.getPiece(4, 3).updateColor(Color2.WHITE, false); // Piece 4
//		board.getPiece(5, 4).updateColor(Color2.WHITE, false); // Piece 5
//		board.getPiece(4, 0).updateColor(Color2.WHITE, false); // Piece 6
		// board.getPiece(row, colum).updateColor(Color2.WHITE, false); // Piece 7
		// board.getPiece(row, colum).updateColor(Color2.WHITE, false); // Piece 8
		// board.getPiece(row, colum).updateColor(Color2.WHITE, false); // Piece 9
		// board.getPiece(row, colum).updateColor(Color2.WHITE, false); // Piece 10
		// board.getPiece(row, colum).updateColor(Color2.WHITE, false); // Piece 11
		// board.getPiece(row, colum).updateColor(Color2.WHITE, false); // Piece 12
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



    }

	// ======================================================================================

	public static void makesKings(Board2 board, int num) {

		// Make all Kings (for Red, or White or Both)
		//
		// num = 0 -> all red become kings
		// num = 1 -> all white become kings
		// num = 2 -> all become kings

		for (int row=0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){

				if (num == 0) {

					if (board.getPiece(row, colum).isRED()){

						board.getPiece(row, colum).promote();
					}
				}

				if (num == 1) {

					if (board.getPiece(row, colum).isWHITE()){

						board.getPiece(row, colum).promote();
					}
				}

				if (num == 2){

					board.getPiece(row, colum).promote();
				}
			}
		}
	}

	// ======================================================================================

	public static void testPieceIsBlocked(Board2 board) {

		// TEST: Run it anywhere in the main while loop of the game but after this code block
		//
		// Clear Terminal
		// Board2.clearTerminal();

		int countr = 0;
		int countw = 0;

		for (int row=0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){

				Piece2 piece = board.getPiece(row, colum);

				if (piece.isRED() && Blocked.isPieceIsBlocked(board, new Point(row, colum), piece.isRED())) {

					System.out.println("RED Blocked by friend: " + row + " " + colum);
					countr++;
				}

				if (piece.isWHITE() && Blocked.isPieceIsBlocked(board, new Point(row, colum), piece.isRED())) {

					System.out.println("WHITE Blocked by friend: " + row + " " + colum);
					countw++;
				}

			}
		}

		System.out.println("\nREDs blocked: " + countr + "\nWHITEs blocked: " + countw);
	}


	// ======================================================================================

	public static void testAllBlockedGameEnd(Board2 board) {

		// TEST: Run it anywhere in the main while loop of the game but after this code block
		//
		// Clear Terminal
		// Board2.clearTerminal();

		int countr = 0;
		int countw = 0;

		for (int row=0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){

				Piece2 piece = board.getPiece(row, colum);


				// true for isRed (red player's turn)
				if (piece.isRED() && GameWon2.allBlockedGameEnd(board)) {

					countr++;
				}

				// false for isRed (white player's turn)
				if (piece.isWHITE() && GameWon2.allBlockedGameEnd(board)) {

					countw++;
				}

			}
		}

		System.out.println("\nREDs all blocked: " + countr + "\nWHITEs all blocked : " + countw);
	}

	// ======================================================================================

}


