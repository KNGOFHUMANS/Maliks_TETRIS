package mino;

import java.awt.Color;
import java.awt.Graphics2D;

import main.GamePanel;
import main.KeyBinds; // import KeyBinds
import main.PlayManager; // import PlayManager

public class Mino {
    public Block b[] = new Block[4];
    public Block tempB[] = new Block[4];
    int autoDropCounter = 0;
    public int direction = 1; // there are 4 directions 1-4
    boolean leftCollision, rightCollision, bottomCollision;
    public boolean active = true;
    public boolean deactivating;
    int deactivateCounter = 0;

// create blocks
    public void create (Color c) {
        b[0] = new Block(c);
        b[1] = new Block(c);
        b[2] = new Block(c);
        b[3] = new Block(c);
        tempB[0] = new Block(c);
        tempB[1] = new Block(c);
        tempB[2] = new Block(c);
        tempB[3] = new Block(c);

    }
    public void setXY(int x, int y) {}
    public void updateXY(int direction) {

        // update position based on direction
        checkRotationCollision();

        if(leftCollision == false && rightCollision == false && bottomCollision == false) {

        // update direction
        this.direction = direction;
        b[0].x = tempB[0].x;
        b[0].y = tempB[0].y;
        b[1].x = tempB[1].x;
        b[1].y = tempB[1].y;
        b[2].x = tempB[2].x;
        b[2].y = tempB[2].y;
        b[3].x = tempB[3].x;
        b[3].y = tempB[3].y;
        }
    }
    // get direction
    public void getDirection1() {}
    public void getDirection2() {}
    public void getDirection3() {}
    public void getDirection4() {}
    public void checkMovementCollision() {
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        // check static block collisions
        checkStaticBlockCollision();

        //  check collisions here
        // for left wall - check if moving left would go out of bounds
        for(int i = 0; i < b.length; i++) {
            if(b[i].x == PlayManager.left_x) {
                leftCollision = true;
            }
        }
        // for right wall - check if moving right would go out of bounds
        for(int i = 0; i < b.length; i++) {
            if(b[i].x + Block.SIZE == PlayManager.right_x) {
                rightCollision = true;
            }
        }
        // for bottom wall - check if moving down would go out of bounds
        for(int i = 0; i < b.length; i++) {
            if(b[i].y + Block.SIZE == PlayManager.bottom_y) {
                bottomCollision = true;
            }
        }

    }
    public void checkRotationCollision() {
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        // check static block collisions
        checkStaticBlockCollision();

        //  check collisions here
        // for left wall - check if moving left would go out of bounds
        for(int i = 0; i < b.length; i++) {
            if(tempB[i].x < PlayManager.left_x) {
                leftCollision = true;
            }
        }
        // for right wall - check if moving right would go out of bounds
        for(int i = 0; i < b.length; i++) {
            if(tempB[i].x + Block.SIZE > PlayManager.right_x) {
                rightCollision = true;
            }
        }
        // for bottom wall - check if moving down would go out of bounds
        for(int i = 0; i < b.length; i++) {
            if(tempB[i].y + Block.SIZE > PlayManager.bottom_y) {
                bottomCollision = true;
            }
        }        
    }
    private void checkStaticBlockCollision() {
        for(int i = 0; i < PlayManager.staticBlocks.size(); i++) {

            int targetX = PlayManager.staticBlocks.get(i).x;
            int targetY = PlayManager.staticBlocks.get(i).y;

            // check down collision
            for (int ii = 0; ii < b.length; ii++) {
                if(b[ii].y + Block.SIZE == targetY && b[ii].x == targetX) {
                    bottomCollision = true;
                }
            }

            // check left collision
            for (int ii = 0; ii < b.length; ii++) {
                if(b[ii].x - Block.SIZE == targetX && b[ii].y == targetY) {
                    leftCollision = true;
                }
            }
            for (int ii = 0; ii < b.length; ii++) {
                if(b[ii].x + Block.SIZE == targetX && b[ii].y == targetY) {
                    rightCollision = true;
                    
                }
            }

        }

    }
    public void update() {

        if(deactivating) {
            deactivating();
        }

        // move mino 

        if(KeyBinds.uP){
            switch(direction) {
                case 1: getDirection2(); break;
                case 2: getDirection3(); break;
                case 3: getDirection4(); break;
                case 4: getDirection1(); break;
            }
            KeyBinds.uP = false;
            GamePanel.se.play(1, false);

        }

        checkMovementCollision();

        if(KeyBinds.dP){
            // if the mino is not colliding with bottom wall it can move down
            if (bottomCollision == false) {
                b[0].y += Block.SIZE;
                b[1].y += Block.SIZE;
                b[2].y += Block.SIZE;
                b[3].y += Block.SIZE;

                // when down key is pressed, reset auto drop counter
                autoDropCounter = 0;
            }
            KeyBinds.dP = false;

        }


        if(KeyBinds.lP){
            if(leftCollision == false) {
                b[0].x -= Block.SIZE;
                b[1].x -= Block.SIZE;
                b[2].x -= Block.SIZE;
                b[3].x -= Block.SIZE;
            }
            KeyBinds.lP = false;

        }
        if(KeyBinds.rP){
            if(rightCollision == false) {
                b[0].x += Block.SIZE;
                b[1].x += Block.SIZE;
                b[2].x += Block.SIZE;
                b[3].x += Block.SIZE;
            }
            KeyBinds.rP = false;
        }


        if(bottomCollision){
            if(deactivating == false) {
                GamePanel.se.play(2, false);
            }
            deactivating = true;
        }
        else {
        autoDropCounter++;
        if(autoDropCounter == PlayManager.dropinterval) {
            // only auto-drop if there's no bottom collision
            if (bottomCollision == false) {
                b[0].y += Block.SIZE;
                b[1].y += Block.SIZE;
                b[2].y += Block.SIZE;
                b[3].y += Block.SIZE;
            autoDropCounter = 0;            
            }
        }
        }
    }
    private void deactivating() {
        deactivateCounter++;

        // after some frames, set active to false
        if(deactivateCounter == 45) {
            deactivateCounter = 0;
            checkMovementCollision();
            if (bottomCollision) {
                active = false;
            }
        }
    }
    public void draw (Graphics2D g2) {

        int margin = 2;
        g2.setColor(b[0].c);
        g2.fillRect(b[0].x+margin, b[0].y+margin, Block.SIZE-(margin*2), Block.SIZE-(margin*2));
        g2.setColor(b[1].c);
        g2.fillRect(b[1].x+margin, b[1].y+margin, Block.SIZE-(margin*2), Block.SIZE-(margin*2));
        g2.setColor(b[2].c);
        g2.fillRect(b[2].x+margin, b[2].y+margin, Block.SIZE-(margin*2), Block.SIZE-(margin*2));
        g2.setColor(b[3].c);
        g2.fillRect(b[3].x+margin, b[3].y+margin, Block.SIZE-(margin*2), Block.SIZE-(margin*2));
    }
}





