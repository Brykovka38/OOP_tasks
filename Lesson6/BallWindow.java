import javax.swing.JFrame;
import java.awt.Color;

public class BallWindow extends JFrame {
    public BallWindow() {
        Color[] colors = {
            Color.RED,
            Color.BLUE,
            Color.GREEN
        };


        Ball[] balls = {
            new Ball(colors[0], 50, 50, 40, 3, 2),
            new Ball(colors[1], 200, 100, 60, 5, 3),
            new Ball(colors[2], 300, 200, 80, 2, 4)
        };

        DrawingPanel panel = new DrawingPanel(balls);
        add(panel);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocation(150, 200);
        setTitle("Ball");
        setResizable(false);
        setVisible(true);

        for (Ball ball: balls) {
            ball.setPanel(panel);
            ball.start();
        }
    }
}