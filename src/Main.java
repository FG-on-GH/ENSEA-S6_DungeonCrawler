import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;

/**
 * Classe principale du jeu.
 * Gère la fenêtre d'affichage, les différents moteurs (moteur de rendu, physique, logique),
 * et la boucle d'état globale du jeu (Ecran titre -> En jeu -> Game Over).
 */
public class Main {

    // Attributs (encapsulés)

    private JFrame displayZoneFrame;
    private RenderEngine renderEngine;
    private GameEngine gameEngine;
    private PhysicEngine physicEngine;

    private Timer renderTimer;
    private Timer gameTimer;
    private Timer physicTimer;
    private Timer gameStateTimer;

    private boolean isGameOver = false;

    /**
     * Constructeur de la classe Main.
     * Initialise la fenêtre et affiche l'écran titre.
     */
    public Main() throws Exception {
        displayZoneFrame = new JFrame("Java Labs - Dungeon Crawler");
        displayZoneFrame.setSize(400, 600);
        displayZoneFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Affichage de l'écran titre au lancement
        TitleScreen titleScreen = new TitleScreen();
        displayZoneFrame.getContentPane().add(titleScreen);
        displayZoneFrame.setVisible(true);

        // Listener pour lancer la toute première partie
        // Utilisation de KeyAdapter pour éviter d'implémenter les méthodes vides de KeyListener
        displayZoneFrame.addKeyListener(new KeyAdapter() {
            boolean isFirstGameStarted = false;

            @Override
            public void keyPressed(KeyEvent e) {
                if (!isFirstGameStarted && e.getKeyCode() == KeyEvent.VK_ENTER) {
                    isFirstGameStarted = true;
                    try {
                        startGame();
                    } catch (Exception ex) {
                        ex.printStackTrace(); // erreur dans la console si le chargement échoue
                    }
                }
            }
        });
    }

    /**
     * Lance une partie de jeu.
     * Crée le niveau, le héros, les moteurs et lance les timers.
     */
    private void startGame() throws Exception {

        // Instanciation des éléments du jeu

        DynamicSprite hero = new DynamicSprite(200, 300,
                ImageIO.read(new File("./img/heroTileSheetLowRes.png")), 48, 50);

        renderEngine = new RenderEngine(displayZoneFrame);
        physicEngine = new PhysicEngine();
        gameEngine = new GameEngine(hero);

        Playground level = new Playground(10, 10, System.currentTimeMillis());
        HealthBar healthBar = new HealthBar(hero);

        // Connexion des éléments aux différents moteurs

        renderEngine.addToRenderList(level.getSpriteList());
        renderEngine.addToRenderList(hero);
        renderEngine.addToRenderList(healthBar);

        physicEngine.addToMovingSpriteList(hero);
        physicEngine.setEnvironment(level.getSolidSpriteList());
        physicEngine.setTraps(level.getTrapList());

        // Configuration de la fenêtre
        setupDisplay(level);

        // ajout des contrôles
        displayZoneFrame.addKeyListener(gameEngine);
        displayZoneFrame.addKeyListener(createGlobalKeyListener());

        // Lancement des timers (boucle de jeu)
        renderTimer = new Timer(50, (time) -> renderEngine.update());
        gameTimer = new Timer(50, (time) -> gameEngine.update());
        physicTimer = new Timer(50, (time) -> physicEngine.update());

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

    /**
     * Méthode auxiliaire pour nettoyer la fenêtre et la redimensionner selon le niveau.
     */
    private void setupDisplay(Playground level) {
        displayZoneFrame.getContentPane().setPreferredSize(new Dimension(level.getLevelWidth(), level.getLevelHeight()));
        displayZoneFrame.pack(); // Adapte la fenêtre à la taille du contenu

        // Nettoyage de la fenêtre et ajout du nouveau moteur graphique
        displayZoneFrame.getContentPane().removeAll();
        displayZoneFrame.getContentPane().add(renderEngine);

        // Retrait des anciens KeyListeners (évite les doublons lors d'un redémarrage)
        for (java.awt.event.KeyListener kl : displayZoneFrame.getKeyListeners()) {
            displayZoneFrame.removeKeyListener(kl);
        }

        displayZoneFrame.revalidate();
        displayZoneFrame.repaint();
    }

    /**
     * fin de partie : arrête la physique/logique et affiche l'écran de Game Over.
     */
    private void triggerGameOver() {
        isGameOver = true;

        // arrête la boucle de jeu
        renderTimer.stop();
        gameTimer.stop();
        physicTimer.stop();
        gameStateTimer.stop();

        // Affichage
        displayZoneFrame.getContentPane().removeAll();
        displayZoneFrame.getContentPane().add(new GOScreen());
        displayZoneFrame.revalidate();
        displayZoneFrame.repaint();
    }

    /**
     * Listener global pour gérer les actions en dehors du gameplay pur (les redémarrages).
     * @return Un KeyAdapter (implémentation partielle de KeyListener)
     */
    private KeyAdapter createGlobalKeyListener() {
        return new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Si le jeu est terminé et qu'on appuie sur Entrée, on relance une partie
                if (isGameOver && e.getKeyCode() == KeyEvent.VK_ENTER) {
                    try {
                        startGame();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        };
    }

    // POINT D'ENTRÉE DU PROGRAMME
    public static void main(String[] args) throws Exception {
        new Main();
    }
}