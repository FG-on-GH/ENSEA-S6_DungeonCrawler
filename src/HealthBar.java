import java.awt.Color;
import java.awt.Graphics;

/**
 * Élément d'interface utilisateur (HUD) affichant la santé actuelle du héros.
 * Implémente Displayable pour être rendu par le RenderEngine.
 */
public class HealthBar implements Displayable {

    // Constantes d'affichage
    private static final int OFFSET_X = 20;
    private static final int OFFSET_Y = 20;
    private static final int BAR_WIDTH = 100;
    private static final int BAR_HEIGHT = 15;
    private static final int TEXT_OFFSET_Y = 12;
    private static final int BAR_OFFSET_X = 30;

    // Attribut
    /** Référence au héros pour lire ses points de vie en temps réel. */
    private DynamicSprite hero;

    /**
     * Constructeur de la barre de vie.
     * @param hero L'entité dont la vie doit être surveillée et affichée.
     */
    public HealthBar(DynamicSprite hero) {
        this.hero = hero;
    }

    // Méthode de l'interface Displayable

    @Override
    public void draw(Graphics g) {
        int currentHealth = hero.getHealth();
        int maxHealth = hero.getMaxHealth();

        // Sécurité si maxHealth est mal initialisé (évite notamment les divisions par 0)
        if (maxHealth <= 0) return;

        // Calcul du pourcentage de vie restant
        double percentage = (double) currentHealth / maxHealth;

        // "HP"
        g.setColor(Color.WHITE);
        g.drawString("HP:", OFFSET_X, OFFSET_Y + TEXT_OFFSET_Y);

        // fond de la barre (gris)
        g.setColor(Color.DARK_GRAY);
        g.fillRect(OFFSET_X + BAR_OFFSET_X, OFFSET_Y, BAR_WIDTH, BAR_HEIGHT);

        // Choix de la couleur en fonction du pourcentage restant
        if (percentage >= 0.5) {
            g.setColor(Color.GREEN);
        } else if (percentage >= 0.25) {
            g.setColor(Color.ORANGE);
        } else {
            g.setColor(Color.RED);
        }

        // jauge de vie restante
        int currentBarWidth = (int) (BAR_WIDTH * percentage);
        g.fillRect(OFFSET_X + BAR_OFFSET_X, OFFSET_Y, currentBarWidth, BAR_HEIGHT);

        // bordure blanche
        g.setColor(Color.WHITE);
        g.drawRect(OFFSET_X + BAR_OFFSET_X, OFFSET_Y, BAR_WIDTH, BAR_HEIGHT);
    }
}