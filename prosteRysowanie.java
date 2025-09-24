import java.awt.*;
import javax.swing.*;

public class prosteRysowanie {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Proste Rysowanie");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(new MyPanel());

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

class MyPanel extends JPanel {
    public MyPanel() {
        setPreferredSize(new Dimension(400, 400));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // prostokąt
        g2d.drawRect(10, 10, 380, 380);

        // koło (owal w kwadracie)
        g2d.drawOval(10, 10, 380, 380);
    }
}
