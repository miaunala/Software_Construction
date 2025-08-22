
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.File;		 // Import the File class
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class ResumeGame {


    public static boolean isFileEmpty() {

        ArrayList<String> read_lines_list = new ArrayList<String>();


        if (existLogFile()) {

            read_lines_list = addLinesToArrayList();
        }
        
        if (read_lines_list.isEmpty()) {
            return true;
        }

        // Default return value
        return false;
    }
    
    
    // =======================================================

    
    public static ArrayList<String> addLinesToArrayList() {

        ArrayList<String> read_lines_list = new ArrayList<String>();


            try (Scanner s = new Scanner(new File("logpieceitems.txt"))) {
                                    
                while (s.hasNextLine()){
                    read_lines_list.add(s.nextLine());
                }
                // Close the new scanner
                s.close();

            } catch (FileNotFoundException e) {

                System.out.println("\nFile 'logpieceitems.txt' does not exist\n");
                e.printStackTrace();
            }
        
        return read_lines_list;

    }

    // =======================================================

    
    public static boolean existLogFile() {
        
        // Create file object for logpieceitems.txt file
        File file = new File("logpieceitems.txt");
                    
        if(!file.exists()) {

            System.out.println("\nFile does not exist\n");
            return false;
        }

        // Default return value
        return true;
    }

    
    public static LinkedList<LinkedList<String>> getMovesForAllIterations() {

		LinkedList<LinkedList<String>> movesByIterations = new LinkedList<LinkedList<String>>();

		try {
			FileReader fr = new FileReader("logpieceitems.txt");
			BufferedReader br = new BufferedReader(fr);
			String line = "";

			while (((line = br.readLine()) != null)) {

				if (line.contains("<iter>")) {

					LinkedList<String> redMoves = new LinkedList<String>();
					LinkedList<String> whiteMoves = new LinkedList<String>();

					while (!line.contains("<\\iter>")) {

						line = br.readLine();

						if (line.contains("<red>")) {

							line = br.readLine();

							while (!line.contains("<\\red>")) {

								redMoves.add(line);
								line = br.readLine();

							}

						}

						if (line.contains("<white>")) {

							line = br.readLine();

							while (!line.contains("<\\white>")) {

								whiteMoves.add(line);
								line = br.readLine();

							}

						}

					}

					movesByIterations.add(redMoves);
					movesByIterations.add(whiteMoves);
				}

			}

			br.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return movesByIterations;
	}



    




    public static List<List<String>> extractRedPieceValues(String game_state) {


        LinkedList<LinkedList<String>> linked_list = new LinkedList<LinkedList<String>>(ResumeGame.getMovesForAllIterations());
        
        // System.out.println(linked_list);
        // -----------------------------------------------------------------
        // Read and add Red pieces' lines to an ArrayList
        List<String> redPieceLines = new ArrayList<>();
        redPieceLines = ResumeGame.addLinesToArrayList();

        // Create a 2d array (for red and white player) to store lists 
        // with 4 elements (int row, int colum, Color2 color, boolean isKing)
        // Meaning, this 2D array list will hold multiple 1D array lists
		List<List<String>> redPieceValues = new ArrayList<>();
        // -----------------------------------------------------------------

         // We convert the game_state string iteration number to integer
        int int_game_state = Integer.parseInt(game_state);


        int indexRedMoves = (2 * int_game_state) - 2;
        int indexWhiteMoves = (2 * int_game_state) - 1;

        LinkedList<String> redMoves = linked_list.get(indexRedMoves);
        LinkedList<String> whiteMoves = linked_list.get(indexWhiteMoves);

        for (int num = 0; num < linked_list.get(indexRedMoves).size(); num++) {
            
            String currentRedMove = redMoves.get(num);
            String[] partsRed = currentRedMove.split(",");
            redPieceValues.add(new ArrayList<String>(Arrays.asList(partsRed[0], partsRed[1], partsRed[2], partsRed[3])));

        }
        
        // Return the red pieces' values after collecting them
        return redPieceValues;   
    }
    // ------------------------------------------------------------------------------------------
        

    public static List<Integer> getIndexOfSubstrningInArrayList(String pattern, List<String> pieceLines) {
        
        List<Integer> indexes = new ArrayList<>();

        for (String line : pieceLines){
            
            if (line.contains(pattern)){
            
                indexes.add(pieceLines.indexOf(line));

            }
        }

        return indexes;
    }

    // ------------------------------------------------------------------------------------------


    public static List<List<String>> extractWhitePieceValues(String game_state) {

        LinkedList<LinkedList<String>> linked_list = new LinkedList<LinkedList<String>>(ResumeGame.getMovesForAllIterations());

        // // -----------------------------------------------------------------
        // // Read and add White pieces' lines to an ArrayList
        List<String> whitePieceLines = new ArrayList<>();
        whitePieceLines = ResumeGame.addLinesToArrayList();

        // // Create a 2d array (for red and white player) to store lists 
        // // with 4 elements (int row, int colum, Color2 color, boolean isKing)
        // // Meaning, this 2D array list will hold multiple 1D array lists
		List<List<String>> whitePieceValues = new ArrayList<>();
        // // -----------------------------------------------------------------


         // We convert the game_state string iteration number to integer
         int int_game_state = Integer.parseInt(game_state);


         int indexWhiteMoves = (2 * int_game_state) - 1;
 

         LinkedList<String> whiteMoves = linked_list.get(indexWhiteMoves);
 
         for (int num = 0; num < linked_list.get(indexWhiteMoves).size(); num++) {
             
             String currentRedMove = whiteMoves.get(num);
             String[] partsRed = currentRedMove.split(",");
             whitePieceValues.add(new ArrayList<String>(Arrays.asList(partsRed[0], partsRed[1], partsRed[2], partsRed[3])));
 
         }
        
        // Return the red pieces' values after collecting them
        return whitePieceValues;   
    }
    // ------------------------------------------------------------------------------------------
        

    
    public static void autoFillResumeBoard(Board2 board, 
                                           List<List<String>> redPieceValues, 
                                           List<List<String>> whitePieceValues) {

        // =================================================
        // Step_1: Initializes every piece with Color2.EMPTY
        // =================================================

        for (int row=0; row < 8; row++){

            for (int colum = 0; colum < 8; colum++){

                board.getPiece(row, colum).updateColor(Color2.EMPTY, false);

            }
        }

        // ===================================================
        // Step_2: You assign the values to the board's pieces
        // ===================================================

        for (int item = 0; item < redPieceValues.size(); item++) {

            int row = Integer.parseInt(redPieceValues.get(item).get(0));
            int colum = Integer.parseInt(redPieceValues.get(item).get(1));
            Color2 color = Color2.RED;
            // boolean isKing = redPieceValues.get(item).get(2) == "false"? false : true;
            boolean isKing = redPieceValues.get(item).get(3).equals("f") ? false : true;
            

            board.getPiece(row, colum).updateColor(color, isKing);    				

        }

        for (int item = 0; item < whitePieceValues.size(); item++) {

            int row = Integer.parseInt(whitePieceValues.get(item).get(0));
            int colum = Integer.parseInt(whitePieceValues.get(item).get(1));
            Color2 color = Color2.WHITE;
            // boolean isKing = whitePieceValues.get(item).get(2) == "false"? false : true;
            boolean isKing = whitePieceValues.get(item).get(3).equals("f")? false : true;
            

            board.getPiece(row, colum).updateColor(color, isKing);    				

        }
    }


    public static boolean resumeGameDecision(Scanner scan, Board2 board) {
      
        // -----------------------------------------------------------
       
        // System.out.print("\n Do you want to resume the game (y/n): ");
            
        // Resume game (y/n)
        String resume = "";
        String resume_scan = "";
        

        boolean isDecisionFormatValid = false;

        while (!isDecisionFormatValid) { 
        
            // -----------------------------------------------------------

            System.out.print("\nDo you want to resume the game (y/n): ");
            
            // Get input resume_scan
            resume_scan = scan.nextLine();

            // Just for readability on the terminal
            System.out.print("\n");
            
            // -----------------------------------------------------------
        
            // What we want our input to have (y/n)
            boolean length_condition = ((resume_scan.length() == 1 
                                         && (resume_scan.charAt(0) == 'y' || resume_scan.charAt(0) == 'n')));


            if (!length_condition) {

                System.out.println("Type 'y' or 'n'");

                isDecisionFormatValid = false;
            }

            if (length_condition) {
                
                // Pass the resume game decision
                resume = resume_scan;
                isDecisionFormatValid = true;
            }
        }

        // -----------------------------------------------------------
        
        if (resume.charAt(0) == 'n') {

            System.out.println("\nInitializing default board\n");
            
            // Update board to default positions
            Test.defaultBoard(board);
			
            return false;
        }

        if (resume.charAt(0) == 'y') {
    
            return true;
        }

        // -----------------------------------------------------------

        // Default return value
        return false;

    }


    public static void printStateAndBoard(int pattern_line) {

         // int lines_to_show = 14;
        // int lines_to_show = 15;
        int lines_to_show = 13;

        // Will hold all the lines of the file
        List<String> lines_list = new ArrayList<String>();

        lines_list = ResumeGame.addLinesToArrayList();
                        

        for (int i = pattern_line; (i < (pattern_line + lines_to_show)) && (lines_list.get(i) != "<\\iter>"); i++) {
            
            System.out.println(lines_list.get(i));    
        }
    }


    public static int getTotalGameStates() {

        List<String> lines_list = new ArrayList<String>();

        lines_list = ResumeGame.addLinesToArrayList();

        
        int total_game_states = 0;
    
        for (String line : lines_list) {

            if (line.contains("<iter>")) {

                ResumeGame.printStateAndBoard(lines_list.indexOf(line));

                total_game_states++;
            }
        }
        return total_game_states;
    }


    
    public static boolean AllDigits(String str_input) {
        
        List<String> char_list = new ArrayList<>();

        // Check if string contains only digits
        for (int i = 0; i < str_input.length(); i++) {

            if (Character.isDigit(str_input.charAt(i))) {
                
                char_list.add(String.valueOf(str_input.charAt(i)));
            }
        }

        if (str_input.length() == char_list.size()) {
            return true;
        }

        return false;
    }



    public static boolean resumeGame(Board2 board, Scanner scan) {

        // Initialize the variable that will hold the resume game state selection
		String game_state = "";
        

        // ==========================================================
        // Return false if the logpieceitems file does not exist
        // OR the file is empty
        if (!ResumeGame.existLogFile() || ResumeGame.isFileEmpty()) {
        
            return false;
        }
    
        // ==========================================================

        // Start screen for the resume phase
        // ---------------------------------
        // Print a logo
        System.out.println("    ____                                   ______                   ");
        System.out.println("   / __ \\___  _______  ______ ___  ___    / ____/___ _____ ___  ___ ");
        System.out.println("  / /_/ / _ \\/ ___/ / / / __ `__ \\/ _ \\  / / __/ __ `/ __ `__ \\/ _ \\");
        System.out.println(" / _, _/  __(__  ) /_/ / / / / / /  __/ / /_/ / /_/ / / / / / /  __/");
        System.out.println("/_/ |_|\\___/____/\\__,_/_/ /_/ /_/\\___/  \\____/\\__,_/_/ /_/ /_/\\___/ ");

        // ==========================================================

        
        if (ResumeGame.resumeGameDecision(scan, board)) {
          
            if (ResumeGame.existLogFile()) {


                int total_game_states = ResumeGame.getTotalGameStates();
                               

                // 1. Extract game iterations from logpieceitems file
                // --------------------------------------------------   
             
                System.out.println("\nHeeeeeeeyyyy! There are " + total_game_states + " total game states");

                // -----------------------------------------------------------


                // 2. Ask player to choose game state from the range
                //    you got from above
                // --------------------------------------------------
                
                System.out.print("\nChoose game state (1-" + total_game_states + "): ");
                
             
                
                boolean is_valid_game_state = false;
             
                while (!is_valid_game_state) {

                    game_state = scan.nextLine();
                 
                    // Input is valid if it's a number and inside the range (1 - total_game_states)
                    if (ResumeGame.AllDigits(game_state) 
                    && (Integer.parseInt(game_state) >= 1 
                    && Integer.parseInt(game_state) <= total_game_states)) {

                        is_valid_game_state = true;                  
                    }
                    
                    else {
                        System.out.print("\n[Warning]: Choose one of the game states (1-" + total_game_states + "): ");
                        is_valid_game_state = false;
                    }
                }

                
                System.out.print("\nResuming game state: " + game_state + "\n\n");

                
                
                // Get user input for game_state

                // NOTE: You need to put Restrictions here as well
                //       for the format of the user's input because
                //       now it whatever we enter it continues modify the board!!!!
                
                                
                
                // 3. Extract pieces' values methods
                // ----------------------------------

                // Red piece values
                List<List<String>> redPieceValues = ResumeGame.extractRedPieceValues(game_state);

                // White piece values
                List<List<String>> whitePieceValues = ResumeGame.extractWhitePieceValues(game_state);


                // 4. Modify (Auto-fill) board
                // ---------------------------

                ResumeGame.autoFillResumeBoard(board, redPieceValues, whitePieceValues);

                // Default return value
                return false;
            }
        }

        // Return false when done modifying the board
        return false;
        
    }
    
}
