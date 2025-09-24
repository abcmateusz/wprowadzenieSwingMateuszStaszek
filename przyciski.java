import java.awt.*;
import javax.swing.*;

public class przyciski extends JPanel {

    public static final int HEIGHT = 100;
    public static final int WIDTH = 300;

    public przyciski() {
        setLayout(new FlowLayout());
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        JButton greenButton = new JButton("Green");
        greenButton.addActionListener(e -> setBackground(Color.GREEN));

        JButton blueButton = new JButton("Blue");
        blueButton.addActionListener(e -> setBackground(Color.BLUE));

        JButton redButton = new JButton("Red");
        redButton.addActionListener(e -> setBackground(Color.RED));

        add(greenButton);
        add(blueButton);
        add(redButton);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Kolorowe przyciski");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new przyciski());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
