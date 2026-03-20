import java.awt.Image;
import java.awt.geom.Rectangle2D;

public class Trap extends Sprite {
    private int damage;

    public Trap(double x, double y, Image image, double width, double height, int damage) {
        super(x, y, image, width, height);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    // HitBox virtuelle pour détecter quand le joueuer marche dessus
    public Rectangle2D getHitBox() {
        return new Rectangle2D.Double(x, y, width, height);
    }
}