
enum Color2 {

	RED,
	WHITE,
	EMPTY,
	OUTOFBOUNDS

}

public class Piece2 {

	private Color2 color;
	private String type;
	private boolean isKing;
	private Boolean isBlocked; // Needs to be Boolean because we initialize it with null
	private Boolean canJump; // Needs to be Boolean because we initialize it with null


	Piece2 (Color2 color, int row, int colum) {

        this.color = color;
		this.isKing = false;
		this.type = "_P";
		// this.isBlocked = null; // With null there errors when unit testing
		this.isBlocked = false;
		this.canJump = null;

    }

	public void promote() {

		this.isKing = true;
		this.type = "_K";
	}


	public boolean isKING() {

		// Ternary operator
		return (type == "_K")? true : false;
	}


	public Color2 getColor() {

		return color;
	}


	public boolean isRED() {

		// Ternary operator
		return (color == Color2.RED)? true : false;
	}

	public boolean isWHITE() {

		// Ternary operator
		return (color == Color2.WHITE)? true : false;
	}

	public boolean isEMPTY() {

		// Ternary operator
		return (color == Color2.EMPTY)? true : false;
	}


	// Returns the representation of the piece
	// as a String to display on the board
	public String showRepresentation() {

		switch(color.name()){

			case "RED":
				return "R" + type;

			case "WHITE":
				return "W" + type;

			case "EMPTY":
				return "   ";

			default:
				return "-1";

		}

	}

	public void updateColor(Color2 color, boolean isKing) {

		if (isKing) {
			promote();
		}

		// demotion of the piece
		else {
			this.isKing = isKing;
			this.type = "_P";
		}

		this.color = color;

	}

	// Block the piece
	public void setBlock(boolean isBlocked) {

		this.isBlocked = isBlocked;

	}

	// Return if its blocked
	public boolean isBlocked() {

		return isBlocked;

	}

	// Piece can jump
	public void setCanJump(boolean canJump) {

		this.canJump = canJump;

	}

	// Return if piece can jump
	public boolean getcanJump() {

		return canJump;

	}
	// -----------------------------------------------------
}

