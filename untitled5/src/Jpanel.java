
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

public class Jpanel extends JPanel {
    public Jpanel() {
        this.setPreferredSize(new Dimension(400, 400));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;
        Rectangle2D rectangle = new Rectangle2D.Double(10.0, 10.0, 380.0, 380.0);
        Ellipse2D circle = new Ellipse2D.Double(10.0, 10.0, 380.0, 380.0);
        g2d.draw(rectangle);
        g2d.draw(circle);
    }
}
