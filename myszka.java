import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class myszka extends JPanel implements MouseListener {

    private int x, y;
    private ArrayList<Point> points = new ArrayList<>();

    public myszka() {
        addMouseListener(this);
        setPreferredSize(new Dimension(200, 200));
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {
        x = e.getX();
        y = e.getY();
        points.add(new Point(x, y));
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, getWidth(), getHeight());
        g2d.setColor(Color.BLACK);
        drawRectangles(g2d);
    }

    private void drawRectangles(Graphics2D g2d) {
        for (Point p : points) {
            g2d.fillRect(p.x, p.y, 10, 10);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mouse Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new myszka());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
