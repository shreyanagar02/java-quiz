import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class loginframe extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private user user;

    public loginframe() {
        user = new user("student", "123");

        setTitle("Login - Quiz Portal");
        setSize(350, 200);
        setLayout(new GridLayout(3, 2));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        loginButton = new JButton("Login");
        add(loginButton);

        loginButton.addActionListener(e -> {
            String u = usernameField.getText();
            String p = new String(passwordField.getPassword());
            if (user.login(u, p)) {
                new quizframe();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials!");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
