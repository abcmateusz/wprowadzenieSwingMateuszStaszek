import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class polaTekstowe extends JPanel {
    private final JTextArea textArea = new JTextArea();
    private final JEditorPane editorPane = new JEditorPane();

    public polaTekstowe() {
        super();
        setLayout(new BorderLayout());
        createPanels();
    }

    private void createPanels() {
        editorPane.setEditable(false);
        editorPane.setContentType("text/html");
        JButton actionButton = new JButton("Podgląd");
        actionButton.addActionListener(new ConvertListener());
        JPanel helpPanel = new JPanel();
        helpPanel.setLayout(new GridLayout(1, 2));
        textArea.setBackground(Color.lightGray);
        helpPanel.add(textArea);
        helpPanel.add(editorPane);
        this.add(helpPanel, BorderLayout.CENTER);
        this.add(actionButton, BorderLayout.SOUTH);
    }

    class ConvertListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            SwingUtilities.invokeLater(() -> {
                String text = textArea.getText();
                editorPane.setText(text);
                editorPane.revalidate();
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("HTML Podgląd");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new polaTekstowe());
            frame.setSize(600, 400);
            frame.setVisible(true);
        });
    }
}
