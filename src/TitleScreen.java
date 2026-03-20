import javax.swing.*;
import java.awt.*;

public class TitleScreen extends JPanel {

    public TitleScreen() {
        this.setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Fungeon Grawler", 20, 250);

        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString("Press ENTER to start", 60, 300);
    }
}