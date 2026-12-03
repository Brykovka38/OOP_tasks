import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

public class Ball extends Thread {
    private final Color color;
    private int x;
    private int y;
    private final int d;

    private int dx;
    private int dy;

    private JPanel panel;

    public Ball(Color color, int x, int y, int d, int dx, int dy) {
        this.color = color;
        this.x = x;
        this.y = y;
        this.d = d;
        this.dx = dx;
        this.dy = dy;
    }

    public void setPanel(JPanel panel) {
        this.panel = panel;
    }

    public synchronized void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, d, d);
    }

    public synchronized void move(int width, int height) {
        x += dx;
        if (x + d >= width) {
            x = width - d;
            dx = -dx;
        } else if (x <= 0) {
            x = 0;
            dx = -dx;
        }

        y += dy;
        if (y + d >= height) {
            y = height - d;
            dy = -dy;
        } else if (y <= 0) {
            y = 0;
            dy = -dy;
        }

    }

    @Override
    public void run () {
        while(!isInterrupted()) {
            move(panel.getWidth(), panel.getHeight());
            panel.repaint();

            try{
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }



}