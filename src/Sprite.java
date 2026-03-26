import java.awt.Graphics;
import java.awt.Image;

/**
 * Classe mère de tous les éléments graphiques du jeu.
 * Implémente l'interface Displayable pour garantir qu'elle possède la capacité d'être dessinée.
 */
public class Sprite implements Displayable {

    // Attributs (accessibles uniquement aux classes filles

    protected double x;
    protected double y;

    // Modificateur 'final' : ces valeurs sont définies à la construction et ne changeront plus.
    protected final Image image;
    protected final double width;
    protected final double height;

    /**
     * Constructeur de base pour tout Sprite.
     * @param x Position initiale sur l'axe X
     * @param y Position initiale sur l'axe Y
     * @param image L'image représentant le Sprite en mémoire
     * @param width La largeur de l'image
     * @param height La hauteur de l'image
     */
    public Sprite(double x, double y, Image image, double width, double height) {
        this.x = x;
        this.y = y;
        this.image = image;
        this.width = width;
        this.height = height;
    }

    // Méthodes de l'interface Displayable

    /**
     * Dessine le Sprite à l'écran.
     * Cette méthode satisfait le contrat exigé par l'interface Displayable.
     * @param g L'objet Graphics fourni par le moteur de rendu (RenderEngine).
     */
    @Override
    public void draw(Graphics g) {
        g.drawImage(image, (int) x, (int) y, null);
    }
}