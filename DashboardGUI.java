package gui;

import entity.AbstractPerson;

import javax.swing.*;
import java.awt.*;

public class DashboardGUI extends JFrame {

    private AbstractPerson currentUser;

    public DashboardGUI(AbstractPerson user) {
        this.currentUser = user;
        initComponents();
    }

    private void initComponents() {
        setTitle("Lost and Found System - Dashboard");
        setSize(460, 310);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getName() + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        JLabel roleLabel = new JLabel("Username: " + currentUser.getUsername(), SwingConstants.CENTER);
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        topPanel.add(welcomeLabel);
        topPanel.add(roleLabel);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        
        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        JButton reportLostBtn  = new JButton("Report Lost Item");
        JButton reportFoundBtn = new JButton("Report Found Item");
        JButton viewLostBtn    = new JButton("View Lost Items");
        JButton viewFoundBtn   = new JButton("View Found Items");

        Font btnFont = new Font("Arial", Font.PLAIN, 13);
        for (JButton b : new JButton[]{reportLostBtn, reportFoundBtn, viewLostBtn, viewFoundBtn}) {
            b.setFont(btnFont);
            b.setPreferredSize(new Dimension(160, 45));
        }

        btnPanel.add(reportLostBtn);
        btnPanel.add(reportFoundBtn);
        btnPanel.add(viewLostBtn);
        btnPanel.add(viewFoundBtn);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(btnFont);
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(logoutBtn);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        reportLostBtn.addActionListener(e  -> { new LostItemGUI(currentUser);       dispose(); });
        reportFoundBtn.addActionListener(e -> { new FoundItemGUI(currentUser);      dispose(); });
        viewLostBtn.addActionListener(e    -> { new ViewItemsGUI(currentUser,"LOST");  dispose(); });
        viewFoundBtn.addActionListener(e   -> { new ViewItemsGUI(currentUser,"FOUND"); dispose(); });

        logoutBtn.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(this, "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) { new LoginGUI(); dispose(); }
        });

        setVisible(true);
    }
}
