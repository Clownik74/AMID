
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Layout extends JFrame {
    public Layout() {
        super("Not Hello World");
        this.setDefaultCloseOperation(3);
        this.setSize(300, 300);
        this.setLocation(50, 50);
        this.setLayout(new FlowLayout());
        this.add(new JButton("Przycisk 1"));
        this.add(new JButton("Przycisk 2"));
        this.add(new JButton("Przycisk 3"));
        this.setVisible(true);
    }
}
