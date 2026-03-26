import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;

/**
 * Classe gérant l'environnement du jeu (le niveau).
 * Permet de charger un niveau depuis un fichier texte ou de le générer procéduralement.
 */
public class Playground {

    // Constantes

    private static final int TRAP_DAMAGE = 10;

    // Seuils de probabilité pour la génération procédurale
    // 10% Arbres, 10% Rocher, 5% Pièges
    private static final int CHANCE_TREE = 10;
    private static final int CHANCE_ROCK = 20;
    private static final int CHANCE_TRAP = 25;

    // Attributs
    private ArrayList<Sprite> environment = new ArrayList<>();
    private int levelWidth;
    private int levelHeight;

    // Références vers les images en mémoire
    private Image imageTree;
    private Image imageGrass;
    private Image imageRock;
    private Image imageTrap;

    // Constructeurs

    /**
     * Constructeur chargeant un niveau depuis un fichier texte.
     * @param pathName Le chemin vers le fichier texte (.txt)
     */
    public Playground(String pathName) {
        try {
            loadImages();
            loadLevelFromFile(pathName);
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du fichier de niveau ou des images : " + pathName);
            e.printStackTrace();
        }
    }

    /**
     * Constructeur générant un niveau de manière procédurale.
     * @param widthInTiles Largeur du niveau en nombre de cases
     * @param heightInTiles Hauteur du niveau en nombre de cases
     * @param seed Graine de génération aléatoire
     */
    public Playground(int widthInTiles, int heightInTiles, long seed) {
        try {
            loadImages();
            generateProceduralLevel(widthInTiles, heightInTiles, seed);
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement des images pour la génération procédurale.");
            e.printStackTrace();
        }
    }

    // Méthodes privées

    /**
     * Charge les ressources graphiques une seule fois pour éviter la duplication de code.
     */
    private void loadImages() throws IOException {
        imageTree = ImageIO.read(new File("./img/tree.png"));
        imageGrass = ImageIO.read(new File("./img/grass.png"));
        imageRock = ImageIO.read(new File("./img/rock.png"));
        imageTrap = ImageIO.read(new File("./img/trap.png"));
    }

    /**
     * Lit un fichier texte et peuple la liste de l'environnement en fonction des caractères.
     */
    private void loadLevelFromFile(String pathName) throws IOException {
        int tileWidth = imageGrass.getWidth(null);
        int tileHeight = imageGrass.getHeight(null);

        BufferedReader bufferedReader = new BufferedReader(new FileReader(pathName));
        String line = bufferedReader.readLine();
        int lineNumber = 0;
        int columnNumber = 0;
        int maxColumn = 0;

        while (line != null) {
            for (byte element : line.getBytes(StandardCharsets.UTF_8)) {
                int x = columnNumber * tileWidth;
                int y = lineNumber * tileHeight;

                switch (element) {
                    case 'T' -> environment.add(new SolidSprite(x, y, imageTree, tileWidth, tileHeight));
                    case ' ' -> environment.add(new Sprite(x, y, imageGrass, tileWidth, tileHeight));
                    case 'R' -> environment.add(new SolidSprite(x, y, imageRock, tileWidth, tileHeight));
                    case 'P' -> environment.add(new Trap(x, y, imageTrap, tileWidth, tileHeight, TRAP_DAMAGE));
                }
                columnNumber++;
            }
            if (columnNumber > maxColumn) {
                maxColumn = columnNumber;
            }
            columnNumber = 0;
            lineNumber++;
            line = bufferedReader.readLine();
        }
        bufferedReader.close();

        // Calcul des dimensions finales du niveau
        this.levelWidth = maxColumn * tileWidth;
        this.levelHeight = lineNumber * tileHeight;
    }

    /**
     * Génère un niveau aléatoire entouré de murs.
     */
    private void generateProceduralLevel(int widthInTiles, int heightInTiles, long seed) {
        int tileWidth = imageGrass.getWidth(null);
        int tileHeight = imageGrass.getHeight(null);
        Random rand = new Random(seed);

        for (int line = 0; line < heightInTiles; line++) {
            for (int column = 0; column < widthInTiles; column++) {
                int x = column * tileWidth;
                int y = line * tileHeight;

                // Les bordures sont toujours infranchissables (arbres)
                if (line == 0 || line == heightInTiles - 1 || column == 0 || column == widthInTiles - 1) {
                    environment.add(new SolidSprite(x, y, imageTree, tileWidth, tileHeight));
                    continue;
                }

                // Zone d'apparition du héros toujours dégagée (herbe)
                if (column >= 3 && column <= 5 && line >= 5 && line <= 7) {
                    environment.add(new Sprite(x, y, imageGrass, tileWidth, tileHeight));
                    continue;
                }

                // Génération aléatoire du reste
                int chance = rand.nextInt(100);

                if (chance < CHANCE_TREE) {
                    environment.add(new SolidSprite(x, y, imageTree, tileWidth, tileHeight));
                } else if (chance < CHANCE_ROCK) {
                    environment.add(new SolidSprite(x, y, imageRock, tileWidth, tileHeight));
                } else if (chance < CHANCE_TRAP) {
                    environment.add(new Trap(x, y, imageTrap, tileWidth, tileHeight, TRAP_DAMAGE));
                } else {
                    environment.add(new Sprite(x, y, imageGrass, tileWidth, tileHeight));
                }
            }
        }

        // Calcul des dimensions finales du niveau
        this.levelWidth = widthInTiles * tileWidth;
        this.levelHeight = heightInTiles * tileHeight;
    }

    // Getters

    public int getLevelWidth() {
        return levelWidth;
    }

    public int getLevelHeight() {
        return levelHeight;
    }

    public ArrayList<Sprite> getSolidSpriteList() {
        ArrayList<Sprite> solidSpriteArrayList = new ArrayList<>();
        for (Sprite sprite : environment) {
            if (sprite instanceof SolidSprite) {
                solidSpriteArrayList.add(sprite);
            }
        }
        return solidSpriteArrayList;
    }

    public ArrayList<Displayable> getSpriteList() {
        ArrayList<Displayable> displayableArrayList = new ArrayList<>();
        for (Sprite sprite : environment) {
            displayableArrayList.add((Displayable) sprite);
        }
        return displayableArrayList;
    }

    public ArrayList<Sprite> getTrapList() {
        ArrayList<Sprite> trapArrayList = new ArrayList<>();
        for (Sprite sprite : environment) {
            if (sprite instanceof Trap) {
                trapArrayList.add(sprite);
            }
        }
        return trapArrayList;
    }
}