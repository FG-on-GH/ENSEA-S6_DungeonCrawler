import java.lang.reflect.Array;
import java.util.ArrayList;

public class PhysicEngine implements Engine{
    private ArrayList<DynamicSprite> movingSpriteList;
    private ArrayList <Sprite> environment;
    private ArrayList<Sprite> traps;

    public PhysicEngine() {
        movingSpriteList = new ArrayList<>();
        environment = new ArrayList<>();
        traps = new ArrayList<>();
    }

    public void addToEnvironmentList(Sprite sprite){
        if (!environment.contains(sprite)){
            environment.add(sprite);
        }
    }

    public void setEnvironment(ArrayList<Sprite> environment){
        this.environment=environment;
    }

    public void setTraps(ArrayList<Sprite> traps) {
        this.traps = traps;
    }

    public void addToMovingSpriteList(DynamicSprite sprite){
        if (!movingSpriteList.contains(sprite)){
            movingSpriteList.add(sprite);
        }
    }

    @Override
    public void update() {
        for(DynamicSprite dynamicSprite : movingSpriteList) {
            // Mouvement classique (avec les murs)
            dynamicSprite.moveIfPossible(environment);

            // Détection des pièges
            for (Sprite sprite : traps) {
                if (sprite instanceof Trap) {
                    Trap trap = (Trap) sprite;
                    // Si la HitBox du héros chevauche la HitBox du piège
                    if (dynamicSprite.getHitBox().intersects(trap.getHitBox())) {
                        dynamicSprite.takeDamage(trap.getDamage());
                    }
                }
            }
        }
    }
}
