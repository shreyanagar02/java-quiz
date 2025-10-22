import javax.swing.*;
import java.awt.*;

public class resultframe extends JFrame {
    public resultframe(int score) {
        setTitle("Quiz Result");
        setSize(300, 150);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel result = new JLabel("Your Score: " + score);
        add(result);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
