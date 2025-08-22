public interface Subject {
   
   public void register(Observer observer);
   public void remove(Observer observer);
   public void notifyObservers();
   public void updatePieceCount(Board2 board);

}
