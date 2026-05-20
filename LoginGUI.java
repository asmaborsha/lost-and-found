package gui;

import entity.AbstractPerson;
import exception.InvalidInputException;
import fileio.UserFileIO;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class LoginGUI extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserFileIO userFileIO;

    public LoginGUI() {
        userFileIO = new UserFileIO();
        initComponents();
    }

    private void initComponents() {
        setTitle("Lost and Found System - Login");
        setSize(380, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Lost and Found System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        mainPanel.add(new JLabel("Username:"), gbc);
        usernameField = new JTextField(18);
        gbc.gridx = 1;
        mainPanel.add(usernameField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        mainPanel.add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField(18);
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        mainPanel.add(loginBtn, gbc);

        JButton signupBtn = new JButton("Don't have an account? Sign Up");
        signupBtn.setBorderPainted(false);
        signupBtn.setContentAreaFilled(false);
        signupBtn.setForeground(Color.BLUE);
        signupBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 4;
        mainPanel.add(signupBtn, gbc);

        add(mainPanel);

        loginBtn.addActionListener(e -> performLogin());
        passwordField.addActionListener(e -> performLogin());
        signupBtn.addActionListener(e -> { new SignupGUI(); dispose(); });

        setVisible(true);
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        try {
            AbstractPerson user = userFileIO.login(username, password);
            if (user == null) {
                JOptionPane.showMessageDialog(this,
                        "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            } else {
                new DashboardGUI(user);
                dispose();
            }
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "File error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
