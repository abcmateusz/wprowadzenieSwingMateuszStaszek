import javax.swing.*;

public class programOkienkowy extends JFrame {
    public programOkienkowy() {
        super("Hello World");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        piw panel = new piw();
        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new programOkienkowy();
    }
}
