package gui;

import entity.AbstractPerson;
import entity.FoundItem;
import exception.InvalidInputException;
import fileio.ItemFileIO;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class FoundItemGUI extends JFrame {

    private AbstractPerson currentUser;
    private JTextField itemNameField, descField, locationField, dateField;
    private ItemFileIO itemFileIO;

    public FoundItemGUI(AbstractPerson user) {
        this.currentUser = user;
        this.itemFileIO  = new ItemFileIO();
        initComponents();
    }

    private void initComponents() {
        setTitle("Lost and Found System - Report Found Item");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Report a Found Item", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(title, gbc);

        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        mainPanel.add(new JLabel("Item Name:"), gbc);
        itemNameField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(itemNameField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        mainPanel.add(new JLabel("Description:"), gbc);
        descField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(descField, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        mainPanel.add(new JLabel("Location:"), gbc);
        locationField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(locationField, gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        mainPanel.add(new JLabel("Date:"), gbc);
        dateField = new JTextField(18);
        gbc.gridx = 1; mainPanel.add(dateField, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JButton submitBtn = new JButton("Submit");
        JButton backBtn   = new JButton("Back");
        btnPanel.add(submitBtn);
        btnPanel.add(backBtn);
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        mainPanel.add(btnPanel, gbc);

        add(mainPanel);

        submitBtn.addActionListener(e -> submit());
        backBtn.addActionListener(e -> { new DashboardGUI(currentUser); dispose(); });

        setVisible(true);
    }

    private void submit() {
        String name = itemNameField.getText().trim();
        String desc = descField.getText().trim();
        String loc  = locationField.getText().trim();
        String date = dateField.getText().trim();
        try {
            itemFileIO.validateItem(name, desc, loc, date);
            itemFileIO.saveItem(new FoundItem(name, desc, loc, date));
            JOptionPane.showMessageDialog(this, "Found item reported successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            itemNameField.setText(""); descField.setText("");
            locationField.setText(""); dateField.setText("");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "File error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
