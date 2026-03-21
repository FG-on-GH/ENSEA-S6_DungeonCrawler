import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;

public class Playground {
    private ArrayList<Sprite> environment = new ArrayList<>();

    private int levelWidth;
    private int levelHeight;

    public Playground (String pathName){
        try{
            final Image imageTree = ImageIO.read(new File("./img/tree.png"));
            final Image imageGrass = ImageIO.read(new File("./img/grass.png"));
            final Image imageRock = ImageIO.read(new File("./img/rock.png"));
            final Image imageTrap = ImageIO.read(new File("./img/trap.png"));

            final int imageTreeWidth = imageTree.getWidth(null);
            final int imageTreeHeight = imageTree.getHeight(null);

            final int imageGrassWidth = imageGrass.getWidth(null);
            final int imageGrassHeight = imageGrass.getHeight(null);

            final int imageRockWidth = imageRock.getWidth(null);
            final int imageRockHeight = imageRock.getHeight(null);

            final int imageTrapWidth = imageTrap.getWidth(null);
            final int imageTrapHeight = imageTrap.getHeight(null);

            BufferedReader bufferedReader = new BufferedReader(new FileReader(pathName));
            String line=bufferedReader.readLine();
            int lineNumber = 0;
            int columnNumber = 0;
            while (line!= null){
                for (byte element : line.getBytes(StandardCharsets.UTF_8)){
                    switch (element){
                        case 'T' : environment.add(new SolidSprite(columnNumber*imageTreeWidth,
                                lineNumber*imageTreeHeight,imageTree, imageTreeWidth, imageTreeHeight));
                                    break;
                        case ' ' : environment.add(new Sprite(columnNumber*imageGrassWidth,
                                lineNumber*imageGrassHeight, imageGrass, imageGrassWidth, imageGrassHeight));
                            break;
                        case 'R' : environment.add(new SolidSprite(columnNumber*imageRockWidth,
                                lineNumber*imageRockHeight, imageRock, imageRockWidth, imageRockHeight));
                            break;
                        case 'P' : environment.add(new Trap(columnNumber*imageTrapWidth,
                                lineNumber*imageTrapHeight, imageTrap, imageTrapWidth, imageTrapHeight, 10)); // 10 points de dégâts
                            break;
                    }
                    columnNumber++;
                }
                columnNumber =0;
                lineNumber++;
                line=bufferedReader.readLine();
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public ArrayList<Sprite> getSolidSpriteList(){
        ArrayList <Sprite> solidSpriteArrayList = new ArrayList<>();
        for (Sprite sprite : environment){
            if (sprite instanceof SolidSprite) solidSpriteArrayList.add(sprite);
        }
        return solidSpriteArrayList;
    }

    public ArrayList<Displayable> getSpriteList(){
        ArrayList <Displayable> displayableArrayList = new ArrayList<>();
        for (Sprite sprite : environment){
            displayableArrayList.add((Displayable) sprite);
        }
        return displayableArrayList;
    }

    public ArrayList<Sprite> getTrapList() {
        ArrayList<Sprite> trapArrayList = new ArrayList<>();
        for (Sprite sprite : environment) {
            if (sprite instanceof Trap) {
                trapArrayList.add(sprite); // Polymorphisme en action !
            }
        }
        return trapArrayList;
    }

    public Playground(int widthInTiles, int heightInTiles, long seed) {
        try {
            // Chargement des images
            final Image imageTree = ImageIO.read(new File("./img/tree.png"));
            final Image imageGrass = ImageIO.read(new File("./img/grass.png"));
            final Image imageRock = ImageIO.read(new File("./img/rock.png"));
            final Image imageTrap = ImageIO.read(new File("./img/trap.png"));

            int tileWidth = imageGrass.getWidth(null); // On suppose que toutes les tuiles font la même taille (ex: 50x50)
            int tileHeight = imageGrass.getHeight(null);

            Random rand = new Random(seed);

            // Parcours grille
            for (int line = 0; line < heightInTiles; line++) {
                for (int column = 0; column < widthInTiles; column++) {

                    int x = column * tileWidth;
                    int y = line * tileHeight;

                    // Les bordures sont toujours des murs
                    if (line == 0 || line == heightInTiles - 1 || column == 0 || column == widthInTiles - 1) {
                        environment.add(new SolidSprite(x, y, imageTree, tileWidth, tileHeight));
                        continue; // On passe directement à la case suivante
                    }

                    // point d'apparition du héros dégagé
                    if (column >= 3 && column <= 5 && line >= 5 && line <= 7) {
                        environment.add(new Sprite(x, y, imageGrass, tileWidth, tileHeight));
                        continue;
                    }

                    int chance = rand.nextInt(100);

                    if (chance < 10) {
                        // 10% arbre
                        environment.add(new SolidSprite(x, y, imageTree, tileWidth, tileHeight));
                    } else if (chance < 20) {
                        // 10% rocher
                        environment.add(new SolidSprite(x, y, imageRock, tileWidth, tileHeight));
                    } else if (chance < 25) {
                        // 5% piège (les nombres de 20 à 24)
                        environment.add(new Trap(x, y, imageTrap, tileWidth, tileHeight, 10));
                    } else {
                        // 75% herbe
                        environment.add(new Sprite(x, y, imageGrass, tileWidth, tileHeight));
                    }
                }

                this.levelWidth = widthInTiles * tileWidth;
                this.levelHeight = heightInTiles * tileHeight;

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getLevelWidth() {
        return levelWidth;
    }

    public int getLevelHeight() {
        return levelHeight;
    }
}
