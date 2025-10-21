import java.awt.EventQueue;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Hello();
                new Buttons();
                new Layout();
                new Jpanel();
                new Keyboard();
                new Mouse();
                new Image();
                new Obraz();
                new Pole();
            }
        });
    }
}