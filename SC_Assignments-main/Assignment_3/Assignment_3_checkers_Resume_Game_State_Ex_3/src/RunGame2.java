
import java.awt.Point;
import java.util.Scanner;
import java.util.ArrayList;


public class RunGame2 {


    public static void main(String[] args) {


		// Create a scanner
		Scanner scan = new Scanner(System.in);


		// Initialize the variable that will hold our input
		String pos_scan = "";


		// ---------------------------------------------------------

		// Create score Subject
		Subject scorePublisher = new ScoreSubject();

		// Create player object
		Player player = new Player(); // Starts at RED

		// Create the default board
		Board2 board = new Board2(scorePublisher);


		// ---------------------------------------------------------

		// Resume Game State
		boolean resumeGame = true;

		while (resumeGame) {
			
			// Condition to resume game or not
			resumeGame = ResumeGame.resumeGame(board, scan);
		}

		// ---------------------------------------------------------


		// Create game logs (overwrites the files if they already exist)
		GameLog.createLogFiles();


		// ---------------------------------------------------------
		// (Modifications for testing before entering the main loop)
		// ---------------------------------------------------------
		//
		// Uncomment after you modified  your scenario in the Board2.java class
		// Test.testGameScenarios(board);


		// Make all Kings (only for Red, or White or Both)
		// Test.makesKings(board, 0);

		// ---------------------------------------------------------



		// Count the number of game loops
		int loop_count = 0;


		// Will hold the past string positions for the log
		ArrayList<String> data = new ArrayList<>();


		// Handles player's turn
		// boolean isRed = true;


		// Handles player's turn
		boolean run = true;

		while(run){

			// Clear Terminal
			// Board2.clearTerminal();

			// Print board
			board.printBoard();


			// -------------[Tests]--------------
			//
			// Test.testPieceIsBlocked(board);
			// Test.testAllBlockedGameEnd(board);
			//
			// -------------[Tests]--------------


			// Show the score
			scorePublisher.updatePieceCount(board);
			GameWon2.showScore(board);

			
			// Check if game is won
			if (GameWon2.gameEnd(board)) {
				break;
			}


			// -------------------------------------------------------------------------
			//					 NEW RunGame structure
			// -------------------------------------------------------------------------

			// Checks and updates the pieces of the board
			// if they are blocked and if they can jump
			// Blocked.updateBoard(board);


			// String color = isRed? "Red" : "White";


			boolean is_valid = false;

			while(!is_valid) {


				// System.out.print("\n" + color + " player enter input: ");
				System.out.print("\n" + player.getTurnStr() + " player enter input: ");


				// Get input for current position (as a string)
				pos_scan = scan.nextLine();


				// ------------------------------------------------------------------------------

				// The main validation method
				// handles all the internal communications
				// with the collaborators to check if the move is valid
				// NOTE: will return a boolean value!

				// is_valid = Move2.mainValidationMethod(pos_scan, isRed, board);
				is_valid = Move2.mainValidationMethod(pos_scan, player.getTurn(), board);

			}


			// 1. Get the right coordinates
			Point[] coordinates = Move2.inputParser(pos_scan);

			// 2. Update board
			Move2.makeMove(coordinates[0], coordinates[1], board, player.getTurn());


			// Write to game logs
			data = GameLog.writeToFiles(board, loop_count, player.getTurn(), pos_scan, data);
			loop_count++;


			// Switch players' turn
			// isRed = !isRed;
			player.changeTurn();

			}

		}
	}


