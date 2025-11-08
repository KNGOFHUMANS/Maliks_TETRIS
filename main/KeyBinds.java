package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyBinds implements KeyListener{

    public static boolean uP, dP, lP, rP, pausePressed;

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();
        if (code == KeyEvent.VK_UP || code == KeyEvent.VK_W) {
            uP = true;
        }
        if (code == KeyEvent.VK_DOWN || code == KeyEvent.VK_S) {
            dP = true;
        }
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
            lP = true;
        }
        if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
            rP = true;
        }
        if (code == KeyEvent.VK_SPACE){
            if(pausePressed) {
                pausePressed = false;
                GamePanel.music.play(0, true);
                GamePanel.music.loop();
            } else {
                pausePressed = true;
                GamePanel.music.stop();
            }
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {}
    
}
