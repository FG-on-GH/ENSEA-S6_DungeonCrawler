import javax.swing.JPanel;
import javax.swing.JFrame;
import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Moteur de rendu graphique du jeu.
 * Hérite de JPanel pour pouvoir être dessiné dans la fenêtre Swing.
 * Implémente Engine pour être mis à jour régulièrement.
 */
public class RenderEngine extends JPanel implements Engine {

    // Attributs
    /**
     * Liste de tous les objets possédant la capacité d'être dessinés à l'écran.
     */
    private ArrayList<Displayable> renderList;

    /**
     * Constructeur du moteur de rendu.
     * @param jFrame La fenêtre principale (Note: paramètre non utilisé dans la logique actuelle,
     * mais conservé pour la compatibilité avec le Main).
     */
    public RenderEngine(JFrame jFrame) {
        renderList = new ArrayList<>();
    }

    // Gestion de la liste de rendu

    /**
     * Ajoute un élément unique à la liste de rendu, s'il n'y est pas déjà.
     * @param displayable L'élément à ajouter.
     */
    public void addToRenderList(Displayable displayable) {
        if (!renderList.contains(displayable)) {
            renderList.add(displayable);
        }
    }

    /**
     * Ajoute une liste complète d'éléments à la liste de rendu.
     * @param displayableList La liste des éléments à ajouter.
     */
    public void addToRenderList(ArrayList<Displayable> displayableList) {
        for (Displayable d : displayableList) {
            addToRenderList(d);
        }
    }

    // Méthodes graphiques

    /**
     * Méthode appelée automatiquement par Swing pour redessiner le composant.
     * Parcourt et dessine tous les éléments de la liste de rendu.
     * @param g L'objet Graphics utilisé pour dessiner.
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g); // Nettoie le panneau avant de redessiner
        for (Displayable renderObject : renderList) {
            renderObject.draw(g);
        }
    }

    /**
     * Méthode du contrat Engine.
     * Demande à Swing de planifier un rafraîchissement visuel (appel indirect à paint).
     */
    @Override
    public void update() {
        this.repaint();
    }
}