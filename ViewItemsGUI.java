package gui;

import entity.AbstractPerson;
import entity.Item;
import fileio.ItemFileIO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class ViewItemsGUI extends JFrame {

    private AbstractPerson currentUser;
    private String itemType;
    private DefaultTableModel tableModel;
    private ItemFileIO itemFileIO;

    public ViewItemsGUI(AbstractPerson user, String itemType) {
        this.currentUser = user;
        this.itemType    = itemType;
        this.itemFileIO  = new ItemFileIO();
        initComponents();
        loadItems();
}
 private void initComponents() {
setTitle("Lost and Found System - " + itemType + " Items");
setSize(650, 400);
 setLocationRelativeTo(null);
JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
 mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
 JLabel titleLabel = new JLabel(itemType + " Items", SwingConstants.CENTER);
titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
 mainPanel.add(titleLabel, BorderLayout.NORTH);
  String[] columns = {"Item Name", "Description", "Location", "Date"};
tableModel = new DefaultTableModel(columns, 0) {
public boolean isCellEditable(int r, int c) { return false; }
 };
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
       table.setRowHeight(24);
    table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
    
    for (int i = 0; i < columns.length; i++) {
       table.getColumnModel().getColumn(i).setPreferredWidth(150);
    }
      mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
JButton backBtn = new JButton("Back to Dashboard");
      JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
  btnPanel.add(backBtn);
    mainPanel.add(btnPanel, BorderLayout.SOUTH);
add(mainPanel);
backBtn.addActionListener(e -> { new DashboardGUI(currentUser); dispose(); });
setVisible(true);
    }

    private void loadItems() {
        tableModel.setRowCount(0);
        try {
  List<Item> items = itemFileIO.getItemsByType(itemType);
        for (Item item : items) {
        tableModel.addRow(new Object[]{
 item.getDescription(),
 item.getLocation(),
 item.getDate()
});
  }
  } catch (IOException ex) {
 JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
 "File Error", JOptionPane.ERROR_MESSAGE);
}
 }
}
