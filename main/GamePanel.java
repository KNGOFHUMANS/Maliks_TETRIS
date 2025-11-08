package main;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;

import java.awt.Graphics2D;
public class GamePanel extends JPanel implements Runnable {
    

    public static final int SCREEN_WIDTH = 1280;
    public static final int SCREEN_HEIGHT = 720;
    final int FPS = 60;
    Thread gameThread;
    PlayManager pm;
    public static Sound music = new Sound();
    public static Sound se = new Sound();


    public GamePanel() {

        // panel settings
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.darkGray);
        this.setLayout(null);
        // implement key listener
        this.addKeyListener(new KeyBinds());
        this.setFocusable(true);

        pm = new PlayManager();


    }
    public void LaunchGame() {
        gameThread = new Thread(this);
        gameThread.start();
        
        music.play(0, true);
        music.loop();
    }

    @Override
    public void run() {
        // game loop
        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        while (gameThread != null) {
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }
    private void update () {
        if(KeyBinds.pausePressed == false && pm.gameOver == false) {
        pm.update();
        }
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // draw here
        Graphics2D g2 = (Graphics2D) g;

        pm.draw(g2);
    }



    }

