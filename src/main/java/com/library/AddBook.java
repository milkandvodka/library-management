package com.library;

import javax.swing.*;
import java.awt.*;

public class AddBook extends JFrame {
    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JButton addButton;

    public AddBook() {
        setTitle("Add Book");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Book ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Title:"));
        titleField = new JTextField();
        panel.add(titleField);

        panel.add(new JLabel("Author:"));
        authorField = new JTextField();
        panel.add(authorField);

        addButton = new JButton("Add Book");
        panel.add(addButton);

        add(panel);

        addButton.addActionListener(e -> {
            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();

            if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            DBHelper.insertBook(id, title, author);
            JOptionPane.showMessageDialog(this, "Book added successfully!");

            idField.setText("");
            titleField.setText("");
            authorField.setText("");
        });
    }
}
