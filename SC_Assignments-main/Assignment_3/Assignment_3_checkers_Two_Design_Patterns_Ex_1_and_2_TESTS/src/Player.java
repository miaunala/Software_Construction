

public class Player {
    
    boolean turn = true;
    PlayerState isRed;
    PlayerState isWhite;
    PlayerState currentState;   

    public Player() {
        isRed = new RedPlayer(this);
        isWhite = new WhitePlayer(this);
        currentState = isRed;
    }

    public boolean getTurn(){ // the name in main
        return currentState.getTurn(); //the name in the implements class
    }

    public String getTurnStr(){
        return currentState.getTurnStr();
    }

    public void changeTurn(){
        currentState.changeTurn();
    }

    void setState(PlayerState state){
        this.currentState = state;    
    }


}
