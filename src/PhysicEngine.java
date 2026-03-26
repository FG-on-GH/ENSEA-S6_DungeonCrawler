import java.util.ArrayList;

/**
 * Moteur physique du jeu.
 * Gère les déplacements des entités mobiles et les détections de collisions (murs, pièges).
 */
public class PhysicEngine implements Engine {

    // Attributs
    private ArrayList<DynamicSprite> movingSpriteList;
    private ArrayList<Sprite> environment;
    private ArrayList<Sprite> traps;

    /**
     * Constructeur du moteur physique.
     * Initialise les listes d'entités qu'il devra gérer.
     */
    public PhysicEngine() {
        this.movingSpriteList = new ArrayList<>();
        this.environment = new ArrayList<>();
        this.traps = new ArrayList<>();
    }

    // Setters

    public void addToEnvironmentList(Sprite sprite) {
        if (!environment.contains(sprite)) {
            environment.add(sprite);
        }
    }

    public void setEnvironment(ArrayList<Sprite> environment) {
        this.environment = environment;
    }

    public void setTraps(ArrayList<Sprite> traps) {
        this.traps = traps;
    }

    public void addToMovingSpriteList(DynamicSprite sprite) {
        if (!movingSpriteList.contains(sprite)) {
            movingSpriteList.add(sprite);
        }
    }

    // Moteur
    @Override
    public void update() {
        for (DynamicSprite dynamicSprite : movingSpriteList) {
            // 1. Déplacement classique du sprite en prenant en compte les obstacles de l'environnement
            dynamicSprite.moveIfPossible(environment);

            // 2. Détection d'éventuels dégâts liés aux pièges présents sur le sol
            detectTrapCollisions(dynamicSprite);
        }
    }

    /**
     * Méthode abstraite permettant de vérifier si un sprite dynamique touche un piège.
     * @param dynamicSprite Le sprite dont on veut vérifier les collisions.
     */
    private void detectTrapCollisions(DynamicSprite dynamicSprite) {
        // Sécurité : si la liste des pièges n'est pas définie, on ne fait rien
        if (traps == null || traps.isEmpty()) {
            return;
        }

        // Parcours de la liste des pièges pour vérifier les collisions
        for (Sprite sprite : traps) {
            if (sprite instanceof Trap) {
                Trap trap = (Trap) sprite;

                if (dynamicSprite.getHitBox().intersects(trap.getHitBox())) {
                    dynamicSprite.takeDamage(trap.getDamage());
                }
            }
        }
    }
}