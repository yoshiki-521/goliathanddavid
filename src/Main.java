import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;



public class Main extends JPanel  implements KeyListener {
    //Set Array
    private Room[] rooms;
    David david;
    Stone stone;
    ArrayList<Stone> stones = new ArrayList<>();
    Goliath goliath;
    private Timer timer;
    private Boolean stopTimer;

    //Interface
    ArrayList<Drawable> drawables = new ArrayList<>();
    interface Drawable {
        void draw(Graphics g);
    }
    //Automatic move
    public void moveRandomly() {
        ArrayList<String> exits = new ArrayList<>();

        if (goliath.getCurrentRoom().getNorthExit() != null) exits.add("NORTH");
        if (goliath.getCurrentRoom().getSouthExit() != null) exits.add("SOUTH");
        if (goliath.getCurrentRoom().getEastExit()  != null) exits.add("EAST");
        if (goliath.getCurrentRoom().getWestExit()  != null) exits.add("WEST");

        if (exits.isEmpty()) {
            return;
        }
        Random rand = new Random();
        String direction = exits.get(rand.nextInt(exits.size()));
        // Move Goliath in the chosen direction
        switch (direction) {
            case "NORTH" -> goliath.moveNorth();
            case "SOUTH" -> goliath.moveSouth();
            case "EAST"  -> goliath.moveEast();
            case "WEST"  -> goliath.moveWest();
        }
    }
    //Check if Goliath and David are in the same room
    private void checkCollision() {
        if (david.getCurrentRoom() != null &&
                goliath.getCurrentRoom() != null &&
                david.getCurrentRoom().equals(goliath.getCurrentRoom())) {

            timer.stop();

            if (david.isArmed()) {
                JOptionPane.showMessageDialog(this,
                        "Congratulations David! You slew Goliath!",
                        "Victory!", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Oh no David! Goliath got you!\nTry again.",
                        "Defeat", JOptionPane.ERROR_MESSAGE);
            }

            reset();
        }
    }

    public Main() {
        addKeyListener(this);
        //instantiate
        rooms = new Room[25];
        setBackground(Color.YELLOW);
        david = new David();
        for (int i=0; i<5; i++) {
            stone = new Stone();
            stones.add(stone);
        }
        goliath = new Goliath();

        //Loop to get 16 boxes
        int index = 0;
        for (int i = 0; i<5; i++) {
            for (int n = 0; n<5; n++) {
                int x = 60 * n + 10;
                int y = 60 * i + 10;
                Room r = new Room(x, y);

                rooms[index] = r;
                index++;
            }
        }

        rooms[0].setEastExit(rooms[1]);
        rooms[0].setSouthExit(rooms[5]);
        rooms[2].setEastExit(rooms[3]);
        rooms[2].setSouthExit(rooms[7]);
        rooms[3].setEastExit(rooms[4]);
        rooms[5].setEastExit(rooms[6]);
        rooms[6].setEastExit(rooms[7]);
        rooms[6].setSouthExit(rooms[11]);
        rooms[8].setEastExit(rooms[9]);
        rooms[8].setSouthExit(rooms[13]);
        rooms[9].setSouthExit(rooms[14]);
        rooms[10].setEastExit(rooms[11]);
        rooms[10].setSouthExit(rooms[15]);
        rooms[11].setSouthExit(rooms[16]);
        rooms[12].setSouthExit(rooms[17]);
        rooms[13].setSouthExit(rooms[18]);
        rooms[14].setSouthExit(rooms[19]);
        rooms[16].setEastExit(rooms[17]);
        rooms[16].setSouthExit(rooms[21]);
        rooms[17].setSouthExit(rooms[22]);
        rooms[19].setSouthExit(rooms[24]);
        rooms[20].setEastExit(rooms[21]);
        rooms[22].setEastExit(rooms[23]);
        rooms[23].setEastExit(rooms[24]);


        david.setCurrentRoom(rooms[20]);
        goliath.setCurrentRoom(rooms[4]);
        stones.get(0).setCurrentRoom(rooms[1]);
        stones.get(1).setCurrentRoom(rooms[5]);
        stones.get(2).setCurrentRoom(rooms[8]);
        stones.get(3).setCurrentRoom(rooms[12]);
        stones.get(4).setCurrentRoom(rooms[18]);

        //Add everything in the interface list
        for (Room r : rooms) {
            drawables.add(r);
        }
        drawables.add(goliath);
        drawables.add(david);
        for (Stone s: stones) {
            drawables.add(s);
        }

        timer = new Timer(1000, e -> {
            moveRandomly();
            repaint();
            checkCollision();
        });
        timer.start();
    }

    //reset method
    private void reset() {
        david.setCurrentRoom(rooms[20]);
        goliath.setCurrentRoom(rooms[4]);
        stones.get(0).setCurrentRoom(rooms[1]);
        stones.get(1).setCurrentRoom(rooms[5]);
        stones.get(2).setCurrentRoom(rooms[8]);
        stones.get(3).setCurrentRoom(rooms[12]);
        stones.get(4).setCurrentRoom(rooms[18]);
        david.reset();
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 25; i++) {
            numbers.add(i);
        }
        Random rand = new Random();
        ArrayList<Sprite> items = new ArrayList<>();
        items.add(david);
        items.add(goliath);
        items.add(stones.get(0));
        items.add(stones.get(1));
        items.add(stones.get(2));
        items.add(stones.get(3));
        items.add(stones.get(4));
        for (Sprite i : items) {
            if (numbers.isEmpty()) break;

            int index = rand.nextInt(numbers.size());
            int chosen = numbers.get(index);
            i.setCurrentRoom(rooms[chosen]);
            numbers.remove(index);        // Important: remove so no duplicates
        }

        timer = new Timer(1000, e -> {
            moveRandomly();
            repaint();
            checkCollision();
        });
        timer.start();
    }



    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        requestFocusInWindow();

        //Drawings
//        g.setColor(Color.BLACK);
//        for (int i = 0; i<25; i++) {
//            rooms[i].draw(g);
//        }
//        david.draw(g);
//        goliath.draw(g);
//        for (Stone s : stones) {
//            if (s.getCurrentRoom() != null) {//if current room is null, an error occurs in position methods
//                s.draw(g);
//            }
//        }
        g.setColor(Color.BLACK);
        for (Main.Drawable d : drawables) {
            if (d != null) {
                d.draw(g);
            }
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Room Grid");

        Main panel = new Main();


        frame.add(panel);
        frame.setSize(320, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        //David
        if (e.getKeyCode()==KeyEvent.VK_UP) {
            david.moveNorth();
        }
        if (e.getKeyCode()==KeyEvent.VK_DOWN) {
            david.moveSouth();
        }
        if (e.getKeyCode()==KeyEvent.VK_RIGHT) {
            david.moveEast();
        }
        if (e.getKeyCode()==KeyEvent.VK_LEFT) {
            david.moveWest();
        }
        //Goliath
        if (e.getKeyCode()==KeyEvent.VK_W) {
            goliath.moveNorth();
        }
        if (e.getKeyCode()==KeyEvent.VK_S) {
            goliath.moveSouth();
        }
        if (e.getKeyCode()==KeyEvent.VK_D) {
            goliath.moveEast();
        }
        if (e.getKeyCode()==KeyEvent.VK_A) {
            goliath.moveWest();
        }

        for (Stone s : stones) {
            if (david.getCurrentRoom().equals(s.getCurrentRoom())) {
                david.pickUpStone();
                s.setCurrentRoom(null);
                break;   // exit loop after picking up one stone
            }
        }

        repaint();//refresh window
        checkCollision();
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

}





