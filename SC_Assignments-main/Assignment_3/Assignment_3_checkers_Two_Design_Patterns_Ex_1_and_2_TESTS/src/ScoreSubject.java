import java.util.ArrayList;
import java.util.List;

public class ScoreSubject implements Subject{
	
   private List<Observer> observers = new ArrayList<Observer>();
   private int redpieces;
   private int whitepieces;

   public int[] getPieceCount(){
      return new int[] {this.redpieces, this.whitepieces};
   }

   public void updatePieceCount(Board2 board){
      board.updateBoard();
      this.redpieces = board.piecesCount()[0];
      this.whitepieces = board.piecesCount()[1];
      notifyObservers();
 }

   public void register(Observer observer){
        observers.add(observer);	
   }

   public void remove(Observer observer){
        observers.remove(observer);
   }


   public void notifyObservers(){
      for (Observer observer : observers) {
         observer.update(redpieces, whitepieces);
      }
   } 	
}

