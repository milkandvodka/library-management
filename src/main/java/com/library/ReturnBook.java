package com.library;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReturnBook extends JFrame {
    private JTextField bookIdField;

    public ReturnBook() {
        setTitle("Return Book");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel bookIdLabel = new JLabel("Book ID:");
        bookIdField = new JTextField(20);

        JButton returnButton = new JButton("Return");

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.add(bookIdLabel);
        panel.add(bookIdField);
        panel.add(returnButton);

        add(panel);

        returnButton.addActionListener(e -> {
            String bookId = bookIdField.getText().trim();
            String returnDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

            boolean success = DBHelper.returnBook(bookId, returnDate);
            if (success) {
                JOptionPane.showMessageDialog(this, "Book returned successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to return book (maybe not issued).");
            }
        });
    }
}
