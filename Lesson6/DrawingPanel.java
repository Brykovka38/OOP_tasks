import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class DrawingPanel extends JPanel {
    private Ball[] balls;

    public DrawingPanel(Ball[] balls) {
        this.balls = balls;
        setBackground(Color.LIGHT_GRAY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Ball ball : balls) {
            ball.draw(g);
        }
    }
}