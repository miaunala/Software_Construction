
import java.awt.Point;
import java.util.Random;


public class RandomKingRule {

	// public static int randomPromote(Board2 board, boolean isRed, int executeOnce) {
	public static void randomPromote(Board2 board, boolean isRed) {

		// Create instance of Random class
		Random rand = new Random();

		// Generate random integer in range 0 to 5
		int rand_index = rand.nextInt(4);


		int rindex = 0;
		int windex = 0;


		Point[] redPoints = new Point[5];
		Point[] whitePoints = new Point[5];

		for (int row=0; row < 8; row++) {

			for (int colum = 0; colum < 8; colum++) {

				Piece2 piece = board.getPiece(row, colum);

				boolean isRedPawn = (piece.isRED() && !piece.isKING());
				boolean isWhitePawn = (piece.isWHITE() && !piece.isKING());


				// --------------------

				if (isRed && isRedPawn && rindex < 5) {

					redPoints[rindex] = new Point(row, colum);
					rindex++;
				}

				if (!isRed && isWhitePawn && windex < 5) {

					whitePoints[windex] = new Point(row, colum);
					windex++;
				}

				// --------------------

			}
		}


		if (isRed && redPoints.length == 5) {

			board.getPiece(redPoints[rand_index].x, redPoints[rand_index].y).promote();

			System.out.println("\nRed player you got a random pawn promotion\n");

		}

		if (!isRed && whitePoints.length == 5) {

			board.getPiece(whitePoints[rand_index].x, whitePoints[rand_index].y).promote();

			System.out.println("\nRed player you got a random pawn promotion\n");

		}

	}
}
