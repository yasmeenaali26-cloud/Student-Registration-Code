package ui;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JFrame {

    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanel() {

        setTitle("Student Registration");
        setSize(400, 300);

        mainPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Student Registration");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(30, 100, 100));

        JLabel usernameLabel = new JLabel("Username");
        username = new JTextField();

        JLabel passwordLabel = new JLabel("Password");
        password = new JPasswordField();

        loginButton = new JButton("Login");
        exitButton = new JButton("Exit");

        loginButton.setBackground(new Color(31, 120, 130));
        loginButton.setForeground(Color.WHITE);

        exitButton.setBackground(new Color(162, 80, 80));
        exitButton.setForeground(Color.WHITE);

        mainPanel.add(title);
        mainPanel.add(usernameLabel);
        mainPanel.add(username);
        mainPanel.add(passwordLabel);
        mainPanel.add(password);
        mainPanel.add(loginButton);
        mainPanel.add(exitButton);

        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {

            String usernameInput = username.getText();
            String passwordInput = new String(password.getPassword());

            if (usernameInput.equals("admin") && passwordInput.equals("admin")) {

                this.dispose();
                new StudentsPanel();

            } else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
