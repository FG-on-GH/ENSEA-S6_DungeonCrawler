import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

/**
 * Représente un sprite mobile dans le jeu (le héros, les ennemis, etc.).
 * Hérite de SolidSprite pour la gestion des collisions.
 */
public class DynamicSprite extends SolidSprite {

    // Constantes

    /** Temps d'invulnérabilité en millisecondes après avoir subi des dégâts. */
    private static final int INVULNERABILITY_DURATION_MS = 2000;

    private final int spriteSheetNumberOfColumn = 10;

    // Déplacements et animations
    private Direction direction = Direction.EAST;
    private double speed = 5;
    private double timeBetweenFrame = 250;
    private boolean isWalking = true;

    // Attributs de vie
    private int health = 100;
    private int maxHealth = 100;
    private long lastDamageTime = 0;

    /**
     * Constructeur de base pour un sprite dynamique.
     */
    public DynamicSprite(double x, double y, Image image, double width, double height) {
        super(x, y, image, width, height);
    }

    /**
     * Vérifie si le déplacement dans la direction actuelle est possible sans collision.
     * @param environment Liste des sprites solides de l'environnement
     * @return true si le chemin est libre, false en cas de collision prévue
     */
    private boolean isMovingPossible(ArrayList<Sprite> environment) {
        Rectangle2D.Double moved = new Rectangle2D.Double();
        switch (direction) {
            case EAST:
                moved.setRect(super.getHitBox().getX() + speed, super.getHitBox().getY(),
                        super.getHitBox().getWidth(), super.getHitBox().getHeight());
                break;
            case WEST:
                moved.setRect(super.getHitBox().getX() - speed, super.getHitBox().getY(),
                        super.getHitBox().getWidth(), super.getHitBox().getHeight());
                break;
            case NORTH:
                moved.setRect(super.getHitBox().getX(), super.getHitBox().getY() - speed,
                        super.getHitBox().getWidth(), super.getHitBox().getHeight());
                break;
            case SOUTH:
                moved.setRect(super.getHitBox().getX(), super.getHitBox().getY() + speed,
                        super.getHitBox().getWidth(), super.getHitBox().getHeight());
                break;
        }

        for (Sprite s : environment) {
            if ((s instanceof SolidSprite) && (s != this)) {
                if (((SolidSprite) s).intersect(moved)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * Applique le déplacement physique du sprite en fonction de sa direction et de sa vitesse.
     */
    private void move() {
        switch (direction) {
            case NORTH -> this.y -= speed;
            case SOUTH -> this.y += speed;
            case EAST -> this.x += speed;
            case WEST -> this.x -= speed;
        }
    }

    /**
     * Tente de déplacer le sprite s'il n'y a pas d'obstacle.
     */
    public void moveIfPossible(ArrayList<Sprite> environment) {
        if (isMovingPossible(environment)) {
            move();
        }
    }

    // Méthodes pour gestion de la vie

    public int getHealth() {
        return this.health;
    }

    public int getMaxHealth() {
        return this.maxHealth;
    }

    /**
     * Inflige des dégâts au sprite s'il n'est pas dans sa période d'invulnérabilité.
     * @param damage Quantité de points de vie à retirer
     */
    public void takeDamage(int damage) {
        long currentTime = System.currentTimeMillis();

        // Vérification de la période d'invulnérabilité
        if (currentTime - lastDamageTime > INVULNERABILITY_DURATION_MS) {
            this.health -= damage;
            lastDamageTime = currentTime;

            if (this.health <= 0) {
                this.health = 0;
                System.out.println("Game Over");
            } else {
                System.out.println("HP left : " + this.health);
            }
        }
    }

    // Rendu graphique

    @Override
    public void draw(Graphics g) {
        int index = (int) (System.currentTimeMillis() / timeBetweenFrame % spriteSheetNumberOfColumn);

        g.drawImage(image, (int) x, (int) y, (int) (x + width), (int) (y + height),
                (int) (index * this.width), (int) (direction.getFrameLineNumber() * height),
                (int) ((index + 1) * this.width), (int) ((direction.getFrameLineNumber() + 1) * this.height), null);
    }
}