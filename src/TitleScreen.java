import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**
 * Écran d'accueil du jeu (Écran Titre).
 * Hérite de JPanel pour s'intégrer directement dans la fenêtre principale du jeu.
 */
public class TitleScreen extends JPanel {

    // Constantes d'affichage
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 30);
    private static final Font TEXT_FONT = new Font("Arial", Font.PLAIN, 15);

    /**
     * Constructeur de l'écran Titre.
     * Définit la couleur de fond par défaut.
     */
    public TitleScreen() {
        this.setBackground(Color.BLACK);
    }

    /**
     * Méthode appelée automatiquement par Swing pour dessiner le composant.
     * @param g L'objet Graphics utilisé pour dessiner à l'écran.
     */
    @Override
    protected void paintComponent(Graphics g) {
        // Nettoyage du panneau
        super.paintComponent(g);

        // titre
        g.setColor(Color.WHITE);
        g.setFont(TITLE_FONT);
        g.drawString("Fungeon Grawler", 20, 250);

        //instruction de démarrage
        g.setFont(TEXT_FONT);
        g.drawString("Press ENTER to start", 60, 300);
    }
}