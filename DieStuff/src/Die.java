public class Die {
    private int numSides;
    private int value;

    Die(){
        numSides = 6;
        value = 1; // temporary
    }

    Die (int n){
        numSides = n;
        roll(); 
    }

    
    public void roll(){
        value = (int) (Math.random() * numSides) + 1;
    }

    public int getValue(){
        return value;
    }
    


}