import java.awt.*;

public class Room implements Main.Drawable {
    private Point pos;
    private Room exitEast;
    private Room exitWest;
    private Room exitNorth;
    private Room exitSouth;

    public static final int SIZE = 50;

    public Room(int x, int y) {
        //Initializing
        pos = new Point(x, y);
        exitEast = null;
        exitWest = null;
        exitNorth = null;
        exitSouth = null;
    }

    public Point getPosition() {
        return pos;
    }

    public void setEastExit(Room r) {
        this.exitEast = r;
        r.exitWest = this;
    }

    public void setNorthExit(Room r) {
        this.exitNorth = r;
        r.exitSouth = this;
    }

    public void setWestExit(Room r) {
        this.exitWest = r;
        r.exitEast = this;
    }

    public void setSouthExit(Room r) {
        this.exitSouth = r;
        r.exitNorth = this;
    }

    //Determine if the room has a certain exit
    public boolean hasNorthExit() {
        if (exitNorth == null) {
            return false;
        } else {
            return true;
        }
    }
    public boolean hasSouthExit() {
        if (exitSouth == null) {
            return false;
        } else {
            return true;
        }
    }
    public boolean hasEastExit() {
        if (exitEast == null) {
            return false;
        } else {
            return true;
        }
    }
    public boolean hasWestExit() {
        if (exitWest == null) {
            return false;
        } else {
            return true;
        }
    }

    //go through to the next room
    public Room getNorthExit() {
        return exitNorth;
    }
    public Room getSouthExit() {
        return exitSouth;
    }
    public Room getEastExit() {
        return exitEast;
    }
    public Room getWestExit() {
        return exitWest;
    }

    //Draw methods
    public void draw(Graphics g) {
        int x = pos.x;
        int y = pos.y;
        int halfGap = 20 / 2;
        int centerX = x + SIZE / 2;
        int centerY = y + SIZE / 2;
        g.setColor(Color.BLACK);

        // ────────────── Top wall (North) ──────────────
        if (exitNorth == null) {
            // Full wall
            g.drawLine(x, y, x + SIZE, y);
        } else {
            // Broken wall with door in middle
            g.drawLine(x, y, centerX - halfGap, y);
            g.drawLine(centerX + halfGap, y, x + SIZE, y);
        }

        // ────────────── Bottom wall (South) ──────────────
        if (exitSouth == null) {
            g.drawLine(x, y + SIZE, x + SIZE, y + SIZE);
        } else {
            g.drawLine(x, y + SIZE, centerX - halfGap, y + SIZE);
            g.drawLine(centerX + halfGap, y + SIZE, x + SIZE, y + SIZE);
            //way to a different room
            g.drawLine(centerX-halfGap, y + SIZE, centerX - halfGap, y + SIZE+10);
            g.drawLine(centerX+halfGap, y + SIZE, centerX + halfGap, y + SIZE+10);
        }

        // ────────────── Left wall (West) ──────────────
        if (exitWest == null) {
            g.drawLine(x, y, x, y + SIZE);
        } else {
            g.drawLine(x, y, x, centerY - halfGap);
            g.drawLine(x, centerY + halfGap, x, y + SIZE);
        }

        // ────────────── Right wall (East) ──────────────
        if (exitEast == null) {
            g.drawLine(x + SIZE, y, x + SIZE, y + SIZE);
        } else {
            g.drawLine(x + SIZE, y, x + SIZE, centerY - halfGap);
            g.drawLine(x + SIZE, centerY + halfGap, x + SIZE, y + SIZE);
            //way to a different room
            g.drawLine(x + SIZE, centerY-halfGap, x + SIZE+10, centerY-halfGap);
            g.drawLine(x + SIZE, centerY+halfGap, x + SIZE+10, centerY+halfGap);
        }
    }
}

