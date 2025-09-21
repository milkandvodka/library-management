package com.library;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class IssueBook extends JFrame {
    private JTextField bookIdField, studentNameField;

    public IssueBook() {
        setTitle("Issue Book");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel bookIdLabel = new JLabel("Book ID:");
        JLabel studentNameLabel = new JLabel("Student Name:");

        bookIdField = new JTextField(20);
        studentNameField = new JTextField(20);

        JButton issueButton = new JButton("Issue");

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(bookIdLabel);
        panel.add(bookIdField);
        panel.add(studentNameLabel);
        panel.add(studentNameField);
        panel.add(issueButton);

        add(panel);

        issueButton.addActionListener(e -> {
            String bookId = bookIdField.getText().trim();
            String studentName = studentNameField.getText().trim();
            String issueDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

            boolean success = DBHelper.issueBook(bookId, studentName, issueDate);
            if (success) {
                JOptionPane.showMessageDialog(this, "Book issued successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to issue book (maybe unavailable).");
            }
        });
    }
}
