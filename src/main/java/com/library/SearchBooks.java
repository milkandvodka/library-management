package com.library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchBooks extends JFrame {
    private JTextField searchField;
    private JTable table;
    private DefaultTableModel model;

    public SearchBooks() {
        setTitle("Search Books");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new FlowLayout());
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        topPanel.add(new JLabel("Enter keyword:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        model = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Available"}, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> performSearch());
    }

    private void performSearch() {
        model.setRowCount(0);
        String keyword = searchField.getText().trim();
        List<String[]> results = DBHelper.searchBooks(keyword);

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No books found!", "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (String[] book : results) {
                model.addRow(book);
            }
        }
    }
}
