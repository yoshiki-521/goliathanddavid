import javax.swing.*;
import java.awt.event.KeyListener;

public class David extends Sprite {
    private int numStones;
    //Constructor
    public David() {
        numStones = 0;
        super();
        image = new ImageIcon("david-1.png");
    }
    public void pickUpStone() {
        numStones++;
    }
    public boolean isArmed() {
        if (numStones==5) {
            return true;
        } else {
            return false;
        }
    }
    public void reset() {
        numStones = 0;
    }
}

