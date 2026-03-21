import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class Main {

    JFrame displayZoneFrame;

    RenderEngine renderEngine;
    GameEngine gameEngine;
    PhysicEngine physicEngine;


    Timer renderTimer;
    Timer gameTimer;
    Timer physicTimer;
    Timer gameStateTimer;
    boolean isGameOver = false;

    private void startGame() throws Exception {
        DynamicSprite hero = new DynamicSprite(200,300,
                ImageIO.read(new File("./img/heroTileSheetLowRes.png")),48,50);

        renderEngine = new RenderEngine(displayZoneFrame);
        physicEngine = new PhysicEngine();
        gameEngine = new GameEngine(hero);
        //Playground level = new Playground("./data/level1.txt");
        Playground level = new Playground(10, 10, System.currentTimeMillis());
        displayZoneFrame.getContentPane().setPreferredSize(new Dimension(level.getLevelWidth(), level.getLevelHeight()));
        displayZoneFrame.pack(); // Ordonne à la fenêtre de s'adapter exactement à la taille du contenu
        HealthBar healthBar = new HealthBar(hero);

        // connection des éléments
        renderEngine.addToRenderList(level.getSpriteList());
        renderEngine.addToRenderList(hero);
        renderEngine.addToRenderList(healthBar);
        physicEngine.addToMovingSpriteList(hero);
        physicEngine.setEnvironment(level.getSolidSpriteList());
        physicEngine.setTraps(level.getTrapList());

        // nettoyage de la fenêtre et nouveau moteur graphique
        displayZoneFrame.getContentPane().removeAll();
        displayZoneFrame.getContentPane().add(renderEngine);

        // retrait des anciens KeyListeners
        for (java.awt.event.KeyListener kl : displayZoneFrame.getKeyListeners()) {
            displayZoneFrame.removeKeyListener(kl);
        }

        // nouveaux KeyListener
        displayZoneFrame.addKeyListener(gameEngine);
        displayZoneFrame.addKeyListener(createGlobalKeyListener()); // On verra cette méthode juste après

        displayZoneFrame.revalidate();
        displayZoneFrame.repaint();

        // lance les Timers
        renderTimer = new Timer(50,(time)-> renderEngine.update());
        gameTimer = new Timer(50,(time)-> gameEngine.update());
        physicTimer = new Timer(50,(time)-> physicEngine.update());

        gameStateTimer = new Timer(50, (time) -> {
            if (hero.getHealth() <= 0) {
                triggerGameOver();
            }
        });

        renderTimer.start();
        gameTimer.start();
        physicTimer.start();
        gameStateTimer.start();

        isGameOver = false;
    }

    private void triggerGameOver() {
        isGameOver = true;

        renderTimer.stop();
        gameTimer.stop();
        physicTimer.stop();
        gameStateTimer.stop();

        displayZoneFrame.getContentPane().removeAll();
        displayZoneFrame.getContentPane().add(new GOScreen());
        displayZoneFrame.revalidate();
        displayZoneFrame.repaint();
    }

    private java.awt.event.KeyListener createGlobalKeyListener() {
        return new java.awt.event.KeyListener() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {}

            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (isGameOver && e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    try {
                        startGame();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }

            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {}
        };
    }

    public Main() throws Exception {
        displayZoneFrame = new JFrame("Java Labs");
        displayZoneFrame.setSize(400,600);
        displayZoneFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // On affiche l'écran titre
        TitleScreen titleScreen = new TitleScreen();
        displayZoneFrame.getContentPane().add(titleScreen);
        displayZoneFrame.setVisible(true);

        // On écoute le clavier pour lancer la TOUTE PREMIÈRE partie
        displayZoneFrame.addKeyListener(new java.awt.event.KeyListener() {
            boolean isFirstGameStarted = false;
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {}
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (!isFirstGameStarted && e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                    isFirstGameStarted = true;
                    try {
                        startGame(); // Lancement du jeu
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {}
        });
    }

    public static void main (String[] args) throws Exception {
	// write your code here
        Main main = new Main();
    }
}
