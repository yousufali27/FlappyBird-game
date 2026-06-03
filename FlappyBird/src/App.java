
import javax.swing.JFrame;

public class App {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Flappy Bird");

        FlappyBird flappyBird = new FlappyBird();

        frame.add(flappyBird);

        frame.pack();

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        frame.setResizable(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);

        flappyBird.requestFocusInWindow();
    }
}