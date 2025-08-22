

public class WhitePlayer implements PlayerState {
    
    Player player;
    boolean turn = false;
    String turnStr = "White";

    public WhitePlayer(Player player){
        this.player = player;
    }

    public boolean getTurn(){
        return turn;
    }

    public void changeTurn(){
        player.setState(player.isRed);
    }

    public String getTurnStr(){
        return turnStr;
    }

    
}
