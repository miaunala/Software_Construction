

public class RedPlayer implements PlayerState {
    
    Player player;
    boolean turn = true;
    String turnStr = "Red";

    public RedPlayer(Player player){
        this.player = player;
    }

    public boolean getTurn(){
        return turn;
    }

    public void changeTurn(){
        player.setState(player.isWhite);
    }

    public String getTurnStr(){
        return turnStr;
    }
}
