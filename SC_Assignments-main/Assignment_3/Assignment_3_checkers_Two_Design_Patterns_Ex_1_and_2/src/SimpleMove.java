
import java.awt.Point;


public class 	SimpleMove {


	public static boolean isValidSimpleMove(Point old_pos, Point new_pos, Board2 board, boolean isRed, boolean isKing) {


		Piece2 oldPiece = board.getPiece(old_pos.x, old_pos.y);
		Piece2 newPiece = board.getPiece(new_pos.x, new_pos.y);

		double distance = Move2.getDistance(old_pos, new_pos);


		if (!((distance == 1.41) || (distance == 2.83))) {

			return false;
		}


		if (!newPiece.isEMPTY()){

			System.out.println("\nError: Destination is not empty");

			return false;
		}

		if (!oldPiece.isRED() == isRed){

			System.out.println("\nError: Player can only move his piece");

			return false;
		}


		if (!isKing) {

			if (!(Move2.isDirectionPositive(old_pos, new_pos) == isRed)) {

				System.out.println("\nError: Player cannot move backwards");

				return false;
			}

		}

		return true;

	}

}
