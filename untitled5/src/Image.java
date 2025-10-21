import javax.swing.JFrame;
import javax.swing.JPanel;

public class Image extends JFrame {
    public Image() {
        super("Rysowanie");
        JPanel panel = new Jpanel();
        this.add(panel);
        this.pack();
        this.setDefaultCloseOperation(3);
        this.setVisible(true);
    }
}