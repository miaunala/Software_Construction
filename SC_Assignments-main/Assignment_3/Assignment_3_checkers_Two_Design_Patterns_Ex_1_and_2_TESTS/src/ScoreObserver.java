
public class ScoreObserver implements Observer{
    
    Subject subject;
    private int redpieces;
    private int whitepieces;

    public ScoreObserver(Subject subject){ //register
       this.subject = subject;
       this.subject.register(this);
    }

    public int getRedCount(){
        return redpieces;
    }

    public int getWhiteCount(){
        return whitepieces;
    }
 
    @Override
    public void update(int redpieces, int whitepieces) {
        this.redpieces = redpieces;
        this.whitepieces = whitepieces;
        // System.out.println("r"+redpieces+" w"+whitepieces);
    }
 }
