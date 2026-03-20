import java.awt.Color;
import java.awt.Graphics;

public class HealthBar implements Displayable {
    private DynamicSprite hero;

    public HealthBar(DynamicSprite hero) {
        this.hero = hero;
    }

    @Override
    public void draw(Graphics g) {
        int currentHealth = hero.getHealth();
        int maxHealth = hero.getMaxHealth();

        // Calcul du pourcentage de vie restant
        double percentage = (double) currentHealth / maxHealth;

        // Positionnement en haut à gauche
        int x = 20;
        int y = 20;
        int barWidth = 100;
        int barHeight = 15;

        // Dessin du texte "HP"
        g.setColor(Color.WHITE);
        g.drawString("HP:", x, y + 12);

        // Dessin du fond de la barre (gris)
        g.setColor(Color.DARK_GRAY);
        g.fillRect(x + 30, y, barWidth, barHeight);

        // Couleur en fonction du pourcentage
        if (percentage >= 0.5) {
            g.setColor(Color.GREEN);
        } else if (percentage >= 0.25) {
            g.setColor(Color.ORANGE);
        } else {
            g.setColor(Color.RED);
        }

        // Dessin de la jauge de vie restante
        int currentBarWidth = (int) (barWidth * percentage);
        g.fillRect(x + 30, y, currentBarWidth, barHeight);

        // Bordure blanche
        g.setColor(Color.WHITE);
        g.drawRect(x + 30, y, barWidth, barHeight);
    }
}