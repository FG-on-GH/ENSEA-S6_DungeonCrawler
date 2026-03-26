import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Moteur logique du jeu.
 * Gère les entrées clavier de l'utilisateur et met à jour l'état du jeu (ici, les actions du héros).
 */
public class GameEngine implements Engine, KeyListener {

    // Attributs

    /**
     * Référence au héros pour pouvoir modifier son état (direction).
     * Attribut privé pour respecter la règle stricte d'encapsulation.
     */
    private DynamicSprite hero;

    /**
     * Constructeur du GameEngine.
     * @param hero Le sprite dynamique contrôlé par le joueur.
     */
    public GameEngine(DynamicSprite hero) {
        this.hero = hero;
    }

    @Override
    public void update() {
    }

    // Méthodes de l'interface KeyListener

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_UP:
                hero.setDirection(Direction.NORTH);
                break;
            case KeyEvent.VK_DOWN:
                hero.setDirection(Direction.SOUTH);
                break;
            case KeyEvent.VK_LEFT:
                hero.setDirection(Direction.WEST);
                break;
            case KeyEvent.VK_RIGHT:
                hero.setDirection(Direction.EAST);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}