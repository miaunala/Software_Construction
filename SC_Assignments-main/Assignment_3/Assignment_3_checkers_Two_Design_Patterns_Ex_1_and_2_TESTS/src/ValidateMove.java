
import java.awt.Point;


public class ValidateMove {


	public static boolean validMove(Point old_pos, Point new_pos, Board2 board, boolean isRed, boolean isKing) {

		// ------------------------------------------------------------
		// [1] Ensure that the player cannot move enemy or empty pieces
		// ------------------------------------------------------------

		if (!board.getPiece(old_pos.x, old_pos.y).isRED() == isRed){

			System.out.println("\nError: Player can only move own piece");

			return false;
		}

		// --------------------------------------
		// [2] Check if pawn and king are blocked
		// --------------------------------------
		//
		// NOTE: It covers all scenarios that a piece is blocked
		//
		// ---------------
		// [Blocked_way_1] Blocked because friend in the diagonal
		// ---------------
		// ---------------
		// [Blocked_way_2] Blocked because we have piece -> enemy -> friend in a diagonal
		// ---------------

		boolean isBlocked = board.getPiece(old_pos.x, old_pos.y).isBlocked();

		if (isBlocked) {
			System.out.println("\n(Warning): This piece is Blocked");
			return false;
		}

		// ----------------------------------------------------------------

		// -------------------------------
		// [3] Force jump over single move
		// -------------------------------

		boolean direction =  board.getPiece(old_pos.x, old_pos.y).isRED();


		Color2 color = direction? Color2.RED : Color2.WHITE;


		int jumpCount = (color == Color2.RED)? board.getJumpCountR() : board.getJumpCountW();


		if (jumpCount > 0 && Move2.getDistance(old_pos, new_pos) == 1.41) {

			System.out.println("\n(Warning): Player has available jump");

			return false;
		};

		// ----------------------------------------------------------------


		// -------------------------------------------------------------------------------
		// [4] Ensure the pawn cannot move backwards (depending if it is "red" or "white")
		// -------------------------------------------------------------------------------

		// NOTE: The following conditions ensure that the pawns "R_P" and "W_K" cannot
		//		 move backwords to their respected direction. Therefore, we don't have
		//		 to create a condition for the king pieces as this does NOT affect them
		//		 and so can move backwards.


		if (isRed && board.getPiece(old_pos.x, old_pos.y).isRED() && new_pos.x < old_pos.x && !isKing){

			System.out.println("\n(Error) Red pawn cannot move backwards\n");
			return false;
		}

		if (!isRed && board.getPiece(old_pos.x, old_pos.y).isWHITE() && new_pos.x > old_pos.x && !isKing){

			System.out.println("\n(Error) White pawn cannot move backwards\n");
			return false;
		}



		// --------------------------------------------------------
		// [5] Check if player tries to move the same cell he is in
		// --------------------------------------------------------
		if (old_pos.x == new_pos.x && old_pos.y == new_pos.y){

			System.out.println("\n(Error) You can't move to the same position you are in\n");
			return false;
		}



		// -------------------------------------------------
		// [6] Check if player tries to capture friend piece
		// -------------------------------------------------

		Point midp = Move2.getMidPoint(old_pos, new_pos);

		if (isRed && board.getPiece(new_pos.x, new_pos.y).isEMPTY()
				&& Move2.getDistance(old_pos, new_pos) == 2.83 && board.getPiece(midp.x, midp.y).isRED()) {

			System.out.println("\n(Error) Red: Cannot capture friend piece\n");
			return false;
		}


		if (!isRed && board.getPiece(new_pos.x, new_pos.y).isEMPTY()
				&& Move2.getDistance(old_pos, new_pos) == 2.83 && board.getPiece(midp.x, midp.y).isWHITE()) {

			System.out.println("\n(Error) White: Cannot capture friend piece\n");
			return false;
		}



		// ----------------------------------------------
		// [7] Ensure that pawns cannot move on the sides
		// ----------------------------------------------

		if (old_pos.x == new_pos.x && Math.abs(old_pos.y - new_pos.y) >= 1){

			System.out.println("\n(Error) Pawns cannot move right/left in a row\n");
			return false;
		}



		// -----------------------------------------------------
		// [8] Ensure that pawns cannot move up/down in a column
		// -----------------------------------------------------

		if (old_pos.y == new_pos.y && Math.abs(old_pos.x - new_pos.x) >= 1){

			System.out.println("\n(Error) Pawns cannot move up/down in a column\n");
			return false;
		}


		// ---------------------------------------------------------------------
		// [9] Ensure that the pieces move diagonally
		// ---------------------------------------------------------------------

		if (!Move2.isDiagonal(old_pos, new_pos) && isRed) {

			String colorstr = isRed? "Red" : "White";

			System.out.println("\n(Error) " + colorstr + " piece can only move diagonally (max 2 squares)\n");
			return false;
		}


		// ------------------------
		// Default return value
		return true;

		// ------------------------
	}

}

