
import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;

import java.io.File;		 // Import the File class
import java.io.FileWriter;   // Import the FileWriter class
import java.io.IOException;  // Import the IOException class to handle errors

public class GameLog {


	public static void gameLog(Board2 board) {

		// Create a 2d array will store lists with 3 elements (Point p, Color2 c, boolean isKing)

		ArrayList<ArrayList<Object>> log_game = new ArrayList<>();


		// Get these 3 items from every piece on the board and store them in the arraylist
		for (int row=0; row < 8; row++) {

			for (int colum = 0; colum < 8; colum++) {

				Point current_pos = new Point(row, colum);

				Piece2 current_Piece = board.getPiece(current_pos.x, current_pos.y);

				Color2 color = current_Piece.getColor();

				boolean isKing = current_Piece.isKING();


				// Store the 3 items in the list
				log_game.add(new ArrayList<Object>(Arrays.asList(current_pos, color, isKing)));

			}
		}

		// (Test) Print the 3 items of the 2nd list of the arraylist log_game
		System.out.println("\n-------------------\n");

		System.out.println(log_game.get(1).get(0));
		System.out.println(log_game.get(1).get(1));
		System.out.println(log_game.get(1).get(2));

		System.out.println("\n-------------------\n");

	}

	// ---------------------------------------------------------------------------

	public static void createLogFiles() {

		try {

			// Erese their contents (if they alread exist)
			// when the game starts
			new FileWriter("logmoves.txt", false).close();
			new FileWriter("logpieceitems.txt", false).close();

			File log1 = new File("logmoves.txt");
			File log2 = new File("logpieceitems.txt");

			log1.createNewFile();
			log2.createNewFile();

		}
		catch (IOException e) {

			System.out.println("An error occurred.");
			e.printStackTrace();
		}
	}


	// ---------------------------------------------------------------------------

	public static ArrayList<String> writeToFiles(Board2 board, int loop_count, boolean isRed, String pos_scan, ArrayList<String> data) {

		GameLog.writeLogItems(board, loop_count, isRed, pos_scan);

		return GameLog.writeLogMoves(board, loop_count, isRed, pos_scan, data);
	}


	// ---------------------------------------------------------------------------

	public static ArrayList<String> writeLogMoves(Board2 board, int loop_count, boolean isRed, String pos_scan, ArrayList<String> data) {


		try {

			// Appends if you add the true keyward
			// Writes (overwrites each time the previous content) without it
			// -------------------------------------------------------------
			FileWriter log_moves = new FileWriter("logmoves.txt", true);

			// What to write in the logmoves.txt file
			log_moves.write("\n----------------[Iteration: " + (loop_count + 1) + "]-----------------\n\n");


			log_moves.write("      a    b    c    d    e    f    g    h\n");
			log_moves.write("  +------------------------------------------+\n");

			for (int row=0; row < 8; row++){

				log_moves.write(8 - row + " | "); // Prints left numbers

				for (int colum = 0; colum < 8; colum++){

					log_moves.write("[" + board.getPiece(row, colum).showRepresentation() + "]");

				}
				// ----------------------

				log_moves.write(" | " + (8 - row) + "\n"); // Prints right numbers

			}

			log_moves.write("  +------------------------------------------+\n");
			log_moves.write("      a    b    c    d    e    f    g    h\n");



			log_moves.write("\n--------------\n");
			log_moves.write("[Steps so far]\n");
			log_moves.write("--------------\n");


			if (loop_count + 1 < 10) {

				if (isRed) {

					data.add("|0" + (loop_count + 1) + "| r: "+ pos_scan +"\n");
				}

				if (!isRed) {

					data.add("|0" + (loop_count + 1) + "| w: "+ pos_scan +"\n");
				}
			}

			if (loop_count + 1 >= 10) {

				if (isRed) {

					data.add("|" + (loop_count + 1) + "| r: "+ pos_scan +"\n");
				}

				if (!isRed) {

					data.add("|" + (loop_count + 1) + "| w: "+ pos_scan +"\n");
				}

			}

			for (int i = 0; i < data.size(); i++) {

				log_moves.write(data.get(i));

			}


			// Close the file
			log_moves.close();


		}
		catch (IOException e) {

			System.out.println("An error occurred.");
			e.printStackTrace();
		}

		return data;
	}



	// ---------------------------------------------------------------------------

	public static void  writeLogItems(Board2 board, int loop_count, boolean isRed, String pos_scan) {

		ArrayList<String> data_items = new ArrayList<>();
		ArrayList<String> reds = new ArrayList<>();
		ArrayList<String> whites = new ArrayList<>();

		try {

			// Appends if you add the true keyward
			// Writes (overwrites each time the previous content) without it
			// -------------------------------------------------------------
			FileWriter log_moves = new FileWriter("logpieceitems.txt", true);

			// What to write in the logmoves.txt file
			log_moves.write("\n----------------[Iteration: " + (loop_count + 1) + "]-----------------\n\n");


			log_moves.write("      a    b    c    d    e    f    g    h\n");
			log_moves.write("  +------------------------------------------+\n");

			for (int row=0; row < 8; row++){

				log_moves.write(8 - row + " | "); // Prints left numbers

				for (int colum = 0; colum < 8; colum++){

					log_moves.write("[" + board.getPiece(row, colum).showRepresentation() + "]");

					// ----------------------
					Piece2 piece = board.getPiece(row, colum);
					String color = (piece.isRED() && !piece.isEMPTY())? "RED":"WHITE";
					boolean isKing = piece.isKING();

					if (loop_count + 1 < 10) {

						if (isRed && !piece.isEMPTY()) {

							data_items.add(String.format("|row=%s,colum=%s,%s,%s|\n", row, colum, color, isKing));
						}

						if (!isRed && !piece.isEMPTY()) {

							data_items.add(String.format("|row=%s,colum=%s,%s,%s|\n", row, colum, color, isKing));
						}
					}

					if (loop_count + 1 >= 10) {

						if (isRed && !piece.isEMPTY()) {

							data_items.add(String.format("|row=%s,colum=%s,%s,%s|\n", row, colum, color, isKing));
						}

						if (!isRed && !piece.isEMPTY()) {

							data_items.add(String.format("|row=%s,colum=%s,%s,%s|\n", row, colum, color, isKing));
						}

					}

				}
					// ----------------------

						log_moves.write(" | " + (8 - row) + "\n"); // Prints right numbers
			}

			log_moves.write("  +------------------------------------------+\n");
			log_moves.write("      a    b    c    d    e    f    g    h\n");




			// Add new line to separate the two results
			log_moves.write("\n");


			// Store the items for Red and Whites in two
			// different ArrayLists so we can access them
			// and display them in a numbering order

			for (int item = 0; item < data_items.size(); item++) {

				if (data_items.get(item).contains("RED")) {

					reds.add(data_items.get(item));

				}

				if (data_items.get(item).contains("WHITE")) {

					whites.add(data_items.get(item));

				}
			}

			log_moves.write("Red pieces\n");
			log_moves.write("----------\n");


			for (int num = 0; num < reds.size(); num++) {

				if (num < 10) {

					log_moves.write("|0"+ (num + 1) + "| " + reds.get(num));
				}

				if (num >= 10) {

					log_moves.write("|"+ (num + 1) + "| " + reds.get(num));
				}

			}


			log_moves.write("\n");


			log_moves.write("White pieces\n");
			log_moves.write("------------\n");

			for (int num2 = 0; num2 < whites.size(); num2++) {

				if (whites.get(num2).contains("WHITE")) {

					if (num2 < 10) {

						log_moves.write("|0"+ (num2 + 1) + "| " + whites.get(num2));
					}

					if (num2 >= 10) {

						log_moves.write("|"+ (num2 + 1) + "| " + whites.get(num2));
					}

				}

			}


			// Close the file
			log_moves.close();

		}
		catch (IOException e) {

			System.out.println("An error occurred.");
			e.printStackTrace();
		}

	}

	// ---------------------------------------------------------------------------
}
