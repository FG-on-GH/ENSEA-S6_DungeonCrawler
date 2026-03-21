import javax.swing.*;
import java.awt.*;

public class GOScreen extends JPanel {

    public GOScreen() {
        this.setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("GAME OVER", 80, 250);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString("It's dangerous to go alone...", 90, 300);

        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString("Restart with ENTER", 90, 350);
    }
}