
import java.awt.Point;


public class GameWon2 {


    public static int[] countPieces(Board2 board) {

		int redpieces = 0;
		int whitepieces = 0;


		for (int row = 0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){


				if (board.getPiece(row, colum).isRED()) {

					redpieces++;
				}

				else if (board.getPiece(row, colum).isWHITE()) {

					whitepieces++;
				}

			}

		}

		// Return a 2d array with the players' pieces
		int[] piecescount = {redpieces, whitepieces};

		return piecescount;

	}



	public static void showScore(Board2 board) {
		Observer score = board.getObserver();

		System.out.println(String.format("\nRed pieces: %s | White pieces: %s\n", score.getRedCount(), score.getWhiteCount()));



	}



	public static boolean gameEnd(Board2 board) {

		//	----------------------------------
		//	Blocked conditions to end the game
		//	----------------------------------
		//
		// [1]. if a player's pieces are all blocked    -> he loses the game
		// [2]. if both players' pieces are all blocked -> the loser is the one with fewer pieces

		if (GameWon2.allBlockedGameEnd(board)) {

			return true;
		}

		// Count players' pieces
		// The one with the most amount of pieces wins
		// -------------------------------------------
		if (GameWon2.countPieces(board)[0] == 0) {

			System.out.println("\n---------------------");
			System.out.println("| White player wins |");
			System.out.println("---------------------\n");
			return true;
		}

		if (GameWon2.countPieces(board)[1] == 0) {

			System.out.println("\n-------------------");
			System.out.println("| Red player wins |");
			System.out.println("-------------------\n");
			return true;
		}

		// ------------------------------------------------------------------------------------

		// Default return value;
		return false;

	}

	// ------------------------------------------------------------------------------------

	// -------------------------
	// Does NOT Work properly!!!
	// -------------------------

    public static boolean allBlockedGameEnd(Board2 board) {

		int red_total_pieces = 0;
		int white_total_pieces = 0;
		int redblocked = 0;
		int whiteblocked = 0;

		for (int row = 0; row < 8; row++){

			for (int colum = 0; colum < 8; colum++){


				// ==========================================================
				// If total_pieces == total_blocked --> player loses the game
				// ==========================================================

				Piece2 piece = board.getPiece(row, colum);


				if (piece.isRED()) {

					red_total_pieces++;
				}

				if (piece.isWHITE()) {

					white_total_pieces++;

				}

				// true for isRed (red player's turn)
				if (piece.isRED() && Blocked.isPieceIsBlocked(board, new Point(row, colum), piece.isRED())) {

					redblocked++;
				}

				// false for isRed (white player's turn)
				if (piece.isWHITE() && Blocked.isPieceIsBlocked(board, new Point(row, colum), piece.isRED())) {

					whiteblocked++;
				}


				// ------------------------------------------
			}

		}


	// ======================================
	// If REDs are blocked and WHITEs are NOT
	// ======================================

	if (red_total_pieces == redblocked && (white_total_pieces != whiteblocked)) {

		System.out.println("\n---------------------");
		System.out.println("| White player wins |");
		System.out.println("---------------------\n");
		return true;
	}

	// ======================================
	// If WHITEs are blocked and REDs are NOT
	// ======================================

	if (white_total_pieces == whiteblocked && (red_total_pieces != redblocked)) {

		System.out.println("\n-------------------");
		System.out.println("| Red player wins |");
		System.out.println("-------------------\n");
		return true;
	}


	// ==============================
	// If REDs and WHITEs are blocked
	// ==============================

	if ((red_total_pieces == redblocked) && (white_total_pieces == whiteblocked)) {

		if (GameWon2.countPieces(board)[0] < GameWon2.countPieces(board)[1]) {

			System.out.println("\n---------------------");
			System.out.println("| White player wins |");
			System.out.println("---------------------\n");
			return true;
		}

		if (GameWon2.countPieces(board)[0] > GameWon2.countPieces(board)[1]) {

			System.out.println("\n-------------------");
			System.out.println("| Red player wins |");
			System.out.println("-------------------\n");
			return true;
		}
	}

	// Default return value
	return false;

   }

}

