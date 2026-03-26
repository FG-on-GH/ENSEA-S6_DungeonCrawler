import java.awt.Image;
import java.awt.geom.Rectangle2D;

/**
 * Représente un élément avec lequel on peut entrer en collision.
 * Hérite de la classe Sprite pour récupérer ses propriétés de base (position, dimensions, image).
 */
public class SolidSprite extends Sprite {

    /**
     * Constructeur d'un sprite solide.
     * Fait appel au constructeur de la classe mère.
     */
    public SolidSprite(double x, double y, Image image, double width, double height) {
        super(x, y, image, width, height);
    }

    /**
     * Calcule et retourne la HitBox du sprite.
     * * @return Un rectangle 2D représentant la zone physique occupée par le sprite.
     */
    public Rectangle2D getHitBox() {
        return new Rectangle2D.Double(x, y, (double) width, (double) height);
    }

    /**
     * Vérifie si la boîte de collision de ce sprite s'intersecte avec une autre boîte.
     * * @param hitBox La boîte de collision de l'autre élément à tester.
     * @return true si les boîtes se chevauchent, false sinon.
     */
    public boolean intersect(Rectangle2D.Double hitBox) {
        return this.getHitBox().intersects(hitBox);
    }
}