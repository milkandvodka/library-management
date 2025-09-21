package com.library;

import javax.swing.*;

public class LibraryApp {
    public static void main(String[] args) {
        DBHelper.initializeDatabase();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Library Management System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 200);
            frame.setLocationRelativeTo(null);

            JButton addBookButton = new JButton("Add Book");
            addBookButton.addActionListener(e -> new AddBook().setVisible(true));

            JButton viewBooksButton = new JButton("View Books");
            viewBooksButton.addActionListener(e -> new ViewBooks().setVisible(true));

            JButton searchBooksButton = new JButton("Search Books");
            searchBooksButton.addActionListener(e -> new SearchBooks().setVisible(true));

            JPanel panel = new JPanel();

            JButton issueBookButton = new JButton("Issue Book");
            issueBookButton.addActionListener(e -> new IssueBook().setVisible(true));

            JButton returnBookButton = new JButton("Return Book");
            returnBookButton.addActionListener(e -> new ReturnBook().setVisible(true));

            panel.add(issueBookButton);
            panel.add(returnBookButton);

            panel.add(searchBooksButton);
            panel.add(addBookButton);
            panel.add(viewBooksButton);
            frame.add(panel);

            frame.setVisible(true);
        });
    }
}
