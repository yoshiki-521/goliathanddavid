import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

abstract class Sprite implements Main.Drawable {
    protected Room currentRoom;
    protected ImageIcon image;

    public Sprite() {
        currentRoom = null;
        image = null;
    }
    public void setCurrentRoom(Room r) {
        this.currentRoom = r;
    }
    public Room getCurrentRoom() {
        return currentRoom;
    }
    public void draw(Graphics g) {
        if (this.getCurrentRoom() != null) {
            image.paintIcon(null, g, currentRoom.getPosition().x, currentRoom.getPosition().y);
        }
    }

    //Moving methods
    public void moveSouth() {
        if (getCurrentRoom().hasSouthExit()) {
            setCurrentRoom(currentRoom.getSouthExit());
        }
    }
    public void moveNorth() {
        if (getCurrentRoom().hasNorthExit()) {
            setCurrentRoom(currentRoom.getNorthExit());
        }
    }
    public void moveEast() {
        if (getCurrentRoom().hasEastExit()) {
            setCurrentRoom(currentRoom.getEastExit());
        }
    }
    public void moveWest() {
        if (getCurrentRoom().hasWestExit()) {
            setCurrentRoom(currentRoom.getWestExit());
        }
    }
}

