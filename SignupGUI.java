package gui;

import entity.User;
import exception.InvalidInputException;
import exception.UserAlreadyExistsException;
import fileio.UserFileIO;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class SignupGUI extends JFrame {

    private JTextField nameField, usernameField, phoneField;
    private JPasswordField passwordField;
    private UserFileIO userFileIO;

    public SignupGUI() {
        userFileIO = new UserFileIO();
        initComponents();
    }

    private void initComponents() {
        setTitle("Lost and Found System - Sign Up");
        setSize(400, 310);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Create New Account", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        mainPanel.add(new JLabel("Full Name:"), gbc);
        nameField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(nameField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        mainPanel.add(new JLabel("Username:"), gbc);
        usernameField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(usernameField, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        mainPanel.add(new JLabel("Phone:"), gbc);
        phoneField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(phoneField, gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        mainPanel.add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField(18);
        gbc.gridx = 1; mainPanel.add(passwordField, gbc);

        JButton registerBtn = new JButton("Register");
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        mainPanel.add(registerBtn, gbc);

        JButton backBtn = new JButton("Already have an account? Login");
        backBtn.setBorderPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setForeground(Color.BLUE);
        backBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy = 6; mainPanel.add(backBtn, gbc);

        add(mainPanel);

        registerBtn.addActionListener(e -> performSignup());
        passwordField.addActionListener(e -> performSignup());
        backBtn.addActionListener(e -> { new LoginGUI(); dispose(); });

        setVisible(true);
    }

    private void performSignup() {
        String name     = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String phone    = phoneField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        try {
            if (name.isEmpty() || username.isEmpty() || phone.isEmpty() || password.isEmpty())
                throw new InvalidInputException("All fields are required.");
            if (username.contains(","))
                throw new InvalidInputException("Username cannot contain commas.");

            userFileIO.saveUser(new User(name, username, password, phone));
            JOptionPane.showMessageDialog(this, "Account created! Please login.", "Success", JOptionPane.INFORMATION_MESSAGE);
            new LoginGUI();
            dispose();
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (UserAlreadyExistsException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "File error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
