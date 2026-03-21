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

    public Main() throws Exception {
        displayZoneFrame = new JFrame("Java Labs");
        displayZoneFrame.setSize(400,600);
        displayZoneFrame.setDefaultCloseOperation(EXIT_ON_CLOSE);

        DynamicSprite hero = new DynamicSprite(200,300,
                ImageIO.read(new File("./img/heroTileSheetLowRes.png")),48,50);

        renderEngine = new RenderEngine(displayZoneFrame);
        physicEngine = new PhysicEngine();
        gameEngine = new GameEngine(hero);

        Playground level = new Playground("./data/level1.txt");
        renderEngine.addToRenderList(level.getSpriteList());
        renderEngine.addToRenderList(hero);
        physicEngine.addToMovingSpriteList(hero);
        physicEngine.setEnvironment(level.getSolidSpriteList());
        physicEngine.setTraps(level.getTrapList());

        HealthBar healthBar = new HealthBar(hero);
        renderEngine.addToRenderList(healthBar); // On ajoute l'interface à l'écran

        Timer renderTimer = new Timer(50,(time)-> renderEngine.update());
        Timer gameTimer = new Timer(50,(time)-> gameEngine.update());
        Timer physicTimer = new Timer(50,(time)-> physicEngine.update());

        Timer gameStateTimer = new Timer(50, (time) -> {
            if (hero.getHealth() <= 0) {

                // On arrête immédiatement tous les moteurs pour geler le jeu
                renderTimer.stop();
                gameTimer.stop();
                physicTimer.stop();

                // On arrête ce timer lui-même pour qu'il ne s'exécute qu'une seule fois
                ((Timer)time.getSource()).stop();

                // On nettoie la fenêtre de jeu
                displayZoneFrame.getContentPane().removeAll();

                // écran Game Over
                displayZoneFrame.getContentPane().add(new GOScreen());

                // On force Swing à redessiner la fenêtre
                displayZoneFrame.revalidate();
                displayZoneFrame.repaint();
            }
        });

        // ÉCRAN TITRE
        TitleScreen titleScreen = new TitleScreen(); // La classe que nous avons créée précédemment
        displayZoneFrame.getContentPane().add(titleScreen); // On affiche le titre, pas le renderEngine
        displayZoneFrame.setVisible(true);

        // transition Titre -> Jeu
        displayZoneFrame.addKeyListener(new java.awt.event.KeyListener() {
            boolean isGameStarted = false; // Pour éviter de lancer les timers plusieurs fois

            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {}

            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                // Si on appuie sur ENTRÉE et que le jeu n'est pas encore lancé
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER && !isGameStarted) {
                    isGameStarted = true;

                    // On nettoie la fenêtre en retirant l'écran titre
                    displayZoneFrame.getContentPane().removeAll();

                    // On ajoute le moteur de rendu graphique du jeu
                    displayZoneFrame.getContentPane().add(renderEngine);

                    // Rafraîchissement obligatoire de la fenêtre Swing
                    displayZoneFrame.revalidate();
                    displayZoneFrame.repaint();

                    // On ajoute le GameEngine pour qu'il surveille les touches directionnelles
                    displayZoneFrame.addKeyListener(gameEngine);

                    // On lance la boucle de jeu
                    renderTimer.start();
                    gameTimer.start();
                    physicTimer.start();
                    gameStateTimer.start();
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
