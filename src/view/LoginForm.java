package view;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    public LoginForm() {
        setTitle("Login - Rental PlayStation");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JButton btnLogin = new JButton("Login");

        panel.add(new JLabel("Username"));
        panel.add(txtUser);
        panel.add(new JLabel("Password"));
        panel.add(txtPass);
        panel.add(new JLabel(""));
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        add(panel);
        setVisible(true);
    }
}
