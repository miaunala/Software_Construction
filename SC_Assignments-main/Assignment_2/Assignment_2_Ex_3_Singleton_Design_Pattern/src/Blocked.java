
import java.awt.Point;


public class Blocked {


	public static Color2[] getNeightborsColor(Board2 board, Point current_pos, boolean direction) {

		// NOTE: direction == isRed


		// NOTE: It will change the sign [(+) if down, (-) if up]
		// (+) of the red
		// (-) of the white
		int d = (direction)? 1 : -1;

		Piece2 R = board.getPiece(current_pos.x + (1*d), current_pos.y + 1);
		Piece2 L = board.getPiece(current_pos.x + (1*d), current_pos.y - 1);

		Piece2 R_2 = board.getPiece(current_pos.x + (2*d), current_pos.y + 2);
		Piece2 L_2 = board.getPiece(current_pos.x + (2*d), current_pos.y - 2);


		// It will contain the colors of the the 4 first corner
		// pieces around our current position
		Color2[] colors = {R.getColor(), L.getColor(), R_2.getColor(), L_2.getColor()};

		// Returns an array of 4 colores (Color2)
		return colors;
	}


	// ==============================================================================
	// How it works: We just check which scenarion the player is allowed to play, and
	//				 we don't need to do any more checks because in any other case
	//				 the piece will be blocked
	// ==============================================================================


	public static boolean isPieceIsBlocked(Board2 board, Point current_pos, boolean direction) {


		Color2 enemy = direction? Color2.WHITE : Color2.RED;


		Color2[] colors = getNeightborsColor(board, current_pos, direction);

		Color2[] colorsOpposite = getNeightborsColor(board, current_pos, !direction);


		// If isKing
		if (board.getPiece(current_pos.x, current_pos.y).isKING()) {

			if (colorsOpposite[0] == Color2.EMPTY || colorsOpposite[1] == Color2.EMPTY) {

				return false;
			}


			// (Right) If 1st is enemy and 2nd is empty --> NOT Blocked
			if (colorsOpposite[0] == enemy && colorsOpposite[2] == Color2.EMPTY) {

				return false;
			}

			// (Left) If 1st is enemy and 2nd is empty --> NOT Blocked
			if (colorsOpposite[1] == enemy && colorsOpposite[3] == Color2.EMPTY) {

				return false;
			}

		}


		if (colors[0] == Color2.EMPTY || colors[1] == Color2.EMPTY) {

			return false;
		}


		// (Right) If 1st is enemy and 2nd is empty --> NOT Blocked
		if (colors[0] == enemy && colors[2] == Color2.EMPTY) {

			return false;
		}

		// (Left) If 1st is enemy and 2nd is empty --> NOT Blocked
		if (colors[1] == enemy && colors[3] == Color2.EMPTY) {

			return false;
		}


		// Default return value
		return true;
	}

	// ==============================================================================


	public static void updateBoard(Board2 board) {


		board.resetJumpCounts();


		for (int row = 0; row < 8; row++) {

			for (int colum = 0; colum < 8; colum++) {

				Piece2 piece = board.getPiece(row, colum);

				boolean isPieceRed = piece.isRED();


				if (!piece.isEMPTY()) {

					boolean canJump = Move2.JumpOverSimpleMove(board, new Point(row, colum), isPieceRed);

					piece.setCanJump(canJump);

					Color2 color = piece.getColor();


					if (canJump) {

						// System.out.println(color + ": " + row + " " + colum);
						board.incrementTotalCanJump(color);

					}


					boolean isBlocked = Blocked.isPieceIsBlocked(board, new Point(row, colum), isPieceRed);

					board.getPiece(row, colum).setBlock(isBlocked);


				}



			}
		}


	}

	// ==============================================================================
}


