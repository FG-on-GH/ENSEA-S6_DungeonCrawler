import java.awt.Image;
import java.awt.geom.Rectangle2D;

/**
 * Représente un piège au sol.
 * Hérite de Sprite pour permettre au héros de marcher dessus
 * sans être bloqué physiquement, tout en détectant la collision pour infliger des dégâts.
 */
public class Trap extends Sprite {

    // Attributs
    /** Quantité de dégâts infligés par le piège. */
    private int damage;

    /**
     * Constructeur d'un piège.
     * @param x Position X
     * @param y Position Y
     * @param image Image du piège
     * @param width Largeur de l'image
     * @param height Hauteur de l'image
     * @param damage Dégâts infligés au contact
     */
    public Trap(double x, double y, Image image, double width, double height, int damage) {
        super(x, y, image, width, height);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    /**
     * Calcule la boîte de collision (HitBox) virtuelle du piège.
     * Permet au moteur physique de détecter quand un élément mobile passe par-dessus.
     * @return Un rectangle représentant la zone de déclenchement du piège.
     */
    public Rectangle2D getHitBox() {
        return new Rectangle2D.Double(x, y, width, height);
    }
}