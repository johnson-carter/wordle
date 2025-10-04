import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;

public class Panel extends JFrame {
    private Color lightBackground = Color.WHITE;
    private Color darkBackground = new Color(50,50,50);
    private Color lightText = Color.BLACK;
    private Color darkText = Color.WHITE;
    private boolean isDarkMode = true;

    public Panel() {
        setTitle("Wordle Game");
        setSize(500, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(isDarkMode ? darkBackground : lightBackground);
        setVisible(true);

        WordPanel wordPanel = new WordPanel(getWidth(), getHeight() / 2);
        add(wordPanel);
    }

    public static void main(String[] args) {
        new Panel();
    }
    
}
class WordPanel extends JPanel {
    // Incorporate borders and additional layers as needed for UI
    private Color lightBackground = new Color(200,200,200);
    private Color darkBackground = new Color(90,90,90);
    private boolean isDarkMode = false;

    public WordPanel(int width, int height) {
        int offset = 5;
        setBounds(offset, offset, width - 2 * offset, height - 2 * offset);
        setBackground(isDarkMode ? darkBackground : lightBackground);
    }
}
