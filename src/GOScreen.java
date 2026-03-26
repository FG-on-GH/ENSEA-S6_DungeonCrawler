import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**
 * Écran de fin de partie (Game Over).
 * Hérite de JPanel pour s'intégrer directement dans la fenêtre principale du jeu.
 */
public class GOScreen extends JPanel {

    // Constantes d'affichage
    // Instanciation des polices une seule fois pour économiser la mémoire
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 40);
    private static final Font TEXT_FONT = new Font("Arial", Font.PLAIN, 15);

    /**
     * Constructeur de l'écran de Game Over.
     * Définit la couleur de fond par défaut.
     */
    public GOScreen() {
        this.setBackground(Color.BLACK);
    }

    /**
     * Méthode appelée automatiquement par Swing pour dessiner le composant.
     * @param g L'objet Graphics utilisé pour dessiner à l'écran.
     */
    @Override
    protected void paintComponent(Graphics g) {
        // nettoyer le panneau (fond noir)
        super.paintComponent(g);

        // titre
        g.setColor(Color.RED);
        g.setFont(TITLE_FONT);
        g.drawString("GAME OVER", 80, 250);

        // sous-titre
        g.setColor(Color.WHITE);
        g.setFont(TEXT_FONT);
        g.drawString("It's dangerous to go alone...", 90, 300);

        // instructions de redémarrage
        g.setColor(Color.GREEN);
        g.setFont(TEXT_FONT);
        g.drawString("Restart with ENTER", 90, 350);
    }
}