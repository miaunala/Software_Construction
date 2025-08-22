
import java.awt.Point;

public class Move2 {


	// The main method that will be in the RunGame2.java file
	// and will comminicate interally with all the collaborators
	// ---------------------------------------------------------

	// public static boolean mainValidationMethod(String pos_scan, boolean isRed, Board2 board) {
	public static boolean mainValidationMethod(String pos_scan, boolean isRed, Board2 board) {

		// Step_1: Check input format
		// --------------------------

		String[] correct_format_inputs = Move2.validateInputFormat(pos_scan);

		if (correct_format_inputs[0] == "invalid"){
			return false;
		}

		// Step_2: Convert string input into Point coordinates
		// ---------------------------------------------------

		Point old_pos = Move2.getInputCoords(correct_format_inputs[0]);
		Point new_pos = Move2.getInputCoords(correct_format_inputs[1]);


		// Step_3: Do the necessary move validations (of any kind)
		// -------------------------------------------------------

		boolean isKing = board.getPiece(old_pos.x, old_pos.y).isKING();


		if (!ValidateMove.validMove(old_pos, new_pos, board, isRed, isKing)){
			return false;
		}

		if (!SimpleMove.isValidSimpleMove(old_pos, new_pos, board, isRed, isKing)){
			return false;
		}

		int specialRule = board.isSpecialRule();

		// Execute the new rule (Random Pawn promotion ONCE when players have 5 pieces each)
		// Only one player gets to have that advantage (the first lucky one that plays in the next round
		// after they both have got 5 pieces)
		if (specialRule == 1 && GameWon2.countPieces(board)[0] == 5 && GameWon2.countPieces(board)[1] == 5) {

			RandomKingRule.randomPromote(board, isRed);
			board.deactivateSpecialRule();

		}

		// Default return value
		return true;
	}


	// --------------------------------------------------------------------
	//							Helper methods
	// --------------------------------------------------------------------

	public static boolean isDirectionPositive(Point old_pos, Point new_pos) {

		int direction =  new_pos.x - old_pos.x;

		return  (direction > 0)? true : false;
	}


	public static boolean isDiagonal(Point old_pos, Point new_pos) {

		if (   (Math.abs(getAngle(old_pos, new_pos)) == 45)
			&& (getDistance(old_pos, new_pos) == 1.41 || getDistance(old_pos, new_pos) == 2.83)) {

			return true;
		}

		return false;
	}


	public static double getDistance(Point old_pos, Point new_pos) {

		double distance = ((double)Math.round(100 * Math.hypot((double)new_pos.x - (double)old_pos.x, (double)new_pos.y - (double)old_pos.y)) / 100);

		return distance;

	}

	public static double getAngle(Point old_pos, Point new_pos) {

		double angle = (double)Math.toDegrees(Math.atan2(Math.abs(new_pos.y - old_pos.y), Math.abs(new_pos.x - old_pos.x)));

		return angle;
	}


	public static Point getMidPoint(Point old_pos, Point new_pos) {


		int row = Math.abs(old_pos.x + new_pos.x) / 2;
		int colum = Math.abs(old_pos.y + new_pos.y) / 2;

		// (Testing)
		// ------------------------
		// System.out.println(old_pos);
		// System.out.println(new_pos);
		// System.out.println(row + " " + colum);
		// ------------------------


		return new Point(row, colum);
	}


	// --------------------------------------------------------------------


    public static String[] validateInputFormat(String pos_scan) {

		/* Accepts the input the user entered and checks if its in a valid format
		 * - If it is, returns the current and future move in a String[] array
		 *   to be passed in the getInputCoords() method and to convert them in actual
		 *   (x,y) coordinates as seen on the board.
		 * - If it is not, it returns a new String[] array with one element: the string "invalid"
		 *   which we use to continue with the next iteration of the main while loop and get
		 *   a new valid input.
		 */

		// List of characters to check for the input
		String letters = "abcdefgh";
		String numbers = "12345678";


		String error_msg = ("\n(Error) Enter a valid move in the format a4xb4\n(NOTE) Input must be in ranges (a-h) and (1-8)\n");

			// What we want our input to have
			boolean length_condition = ((pos_scan.length() == 5
										 && Character.isLetter(pos_scan.charAt(0))
										 && Character.isDigit(pos_scan.charAt(1))
										 && pos_scan.charAt(2) == 'x'
										 && Character.isLetter(pos_scan.charAt(3))
										 && Character.isDigit(pos_scan.charAt(4))));


			if (!length_condition) {

				System.out.println(error_msg);

				String[] arr = {"invalid"};

				return arr;
			}

			// Split the input into a char array with 2 elements of 2 characters each
			String[] moves = pos_scan.split("x");


			// Check after we checked the input to be in format a3xb4
			// Now, we just need to check if the two characters of each input position is in format "a3" and not "3a"
			boolean type_conditionFrom_1 = letters.contains(moves[0].substring(0,1)) && numbers.contains(moves[0].substring(1));

			boolean type_conditionTo_1 = letters.contains(moves[1].substring(0,1)) && numbers.contains(moves[1].substring(1));


			if (!(type_conditionFrom_1) || !(type_conditionTo_1)) {

				System.out.println(error_msg);

				String[] arr = {"invalid"};

				return arr;
			}

		return moves;
	}


	public static Point[] inputParser(String pos_scan) {

			String[] moves = pos_scan.split("x");

			Point A = getInputCoords(moves[0]);
			Point B = getInputCoords(moves[1]);

			Point[] arr = {A, B};

			return arr;



	}

	public static Point getInputCoords(String array) {

		/*
		 *	Take the validated string input "a3", convert it into integers and return a Point object
		 */

		int col = array.charAt(0) - 'a';
		int row = 8 - Integer.parseInt("" + array.charAt(1));

		return new Point (row, col);
	}



	public static void makeMove(Point old_pos, Point new_pos, Board2 board, boolean isRed) {

		/*
		 *	Updates the properties of the square/piece of the board:
		 */

		Piece2 oldPiece = board.getPiece(old_pos.x, old_pos.y);
		Piece2 newPiece = board.getPiece(new_pos.x, new_pos.y);

		// If either the piece is already a King ("R_K" or "W_K") OR the next possible move is
		// at newX = 0 (for "red" pawn) or newX = 7 (for "white") change the new cell's label accordingly
		// and change the label from the previous cell to Empty


		Color2 color = isRed? Color2.RED : Color2.WHITE;

		double dist = Move2.getDistance(old_pos, new_pos);

		boolean isKing = oldPiece.isKING();


		if ((new_pos.x == 7 && isRed) || (new_pos.x == 0 && !isRed)) {

			isKing = true;
		}


		// Do simple move (we could also use an if() with the dist == 1.41)
		// --------------

		newPiece.updateColor(color, isKing);

		oldPiece.updateColor(Color2.EMPTY, false);


		// Single Jump
		// -----------

		if (dist == 2.83) {

			// Remove piece in between
			Point midp = Move2.getMidPoint(old_pos, new_pos);

			board.getPiece(midp.x, midp.y).updateColor(Color2.EMPTY, false);


			// Multiple Jumps
			boolean multjump = true;

			while (multjump) {

				multjump = multipleJump(new_pos, board, color, isRed, isKing);
			}

		}

		// ---------------------------------------------------------
	}

	public static boolean multipleJump(Point current_pos, Board2 board, Color2 color, boolean isRed, boolean isKing) {


		Point downleft_pos = new Point(current_pos.x + 2, current_pos.y - 2);
		Point downright_pos = new Point(current_pos.x + 2, current_pos.y + 2);

		Point upleft_pos = new Point(current_pos.x - 2, current_pos.y - 2);
		Point upright_pos = new Point(current_pos.x - 2, current_pos.y + 2);

		Point[] diag_pos = {downleft_pos, downright_pos, upleft_pos, upright_pos};


		for (int i = 0; i < diag_pos.length; i++) {

			Point midp = Move2.getMidPoint(current_pos, diag_pos[i]);

			// boolean condition = Move2.isDiagonal(current_pos, diag_pos[i])
			boolean condition =	Move2.getDistance(current_pos, diag_pos[i]) == 2.83

								&& board.getPiece(diag_pos[i].x, diag_pos[i].y).isEMPTY()

								&& board.getPiece(midp.x, midp.y).getColor() != color
								&& !board.getPiece(midp.x, midp.y).isEMPTY();


			if (condition) {

				// When a piece reaches the end of the board (after a jump or multiple jump)
				// it becomes king and this ends the player's turn without without continuing
				// with any other available jump. In the next player's turn, if a multiple
				// jump is still available it initiates it as normal
				if ((diag_pos[i].x == 7 && isRed) || (diag_pos[i].x == 0 && !isRed)) {

					isKing = true;
				}

				makeJump(current_pos, diag_pos[i], board, color, isRed, isKing);
				return true;
			}
		}

		return false;
	}


	public static void makeJump(Point old_pos, Point new_pos, Board2 board, Color2 color, boolean isRed, boolean isKing) {

		Piece2 oldPiece = board.getPiece(old_pos.x, old_pos.y);
		Piece2 newPiece = board.getPiece(new_pos.x, new_pos.y);

		newPiece.updateColor(color, isKing);

		oldPiece.updateColor(Color2.EMPTY, false);


		Point midp = Move2.getMidPoint(old_pos, new_pos);

		board.getPiece(midp.x, midp.y).updateColor(Color2.EMPTY, false);

	}

	// ---------------------------------------------------------

	// NOTE: Force player to pick a jump over a simple move
	//
	// NOTE: You don't have to but after you check that the player has jump(s)
	//       in the message that you will show him before you make him enter
	//       a new input position you can tell him which are the available jumps he has
	//
	// NOTE: We need the new position that the player enters to check if its a simple move

	public static boolean JumpOverSimpleMove(Board2 board, Point current_pos, boolean direction) {


		Color2 enemy = direction? Color2.WHITE : Color2.RED;


		Color2[] colors = Blocked.getNeightborsColor(board, current_pos, direction);

		Color2[] colorsOpposite = Blocked.getNeightborsColor(board, current_pos, !direction);


		// If isKing
		if (board.getPiece(current_pos.x, current_pos.y).isKING()) {


				// (Right) If 1st is enemy and 2nd is empty --> NOT Blocked
				if (colorsOpposite[0] == enemy && colorsOpposite[2] == Color2.EMPTY) {

					return true;
				}

				// (Left) If 1st is enemy and 2nd is empty --> NOT Blocked
				if (colorsOpposite[1] == enemy && colorsOpposite[3] == Color2.EMPTY) {

					return true;
				}

		}

		// Returns true if players is trying to move to empty cell (simple move)
		// but there is available jump from current position

			// (Right) If 1st is enemy and 2nd is empty --> NOT Blocked
			if (colors[0] == enemy && colors[2] == Color2.EMPTY) {

				return true;
			}

			// (Left) If 1st is enemy and 2nd is empty --> NOT Blocked
			if (colors[1] == enemy && colors[3] == Color2.EMPTY) {

				return true;
			}

		// Default return value
		return false;
	}

	// ---------------------------------------------------------
}

