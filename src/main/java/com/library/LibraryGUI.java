package com.library;

import javax.swing.*;
import java.awt.*;

public class LibraryGUI {
    public void createAndShowGUI() {
        JFrame frame = new JFrame("Library Management System");

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));

        JButton addBookBtn = new JButton("Add Book");
        JButton viewBooksBtn = new JButton("View Books");
        JButton issueBookBtn = new JButton("Issue Book");
        JButton returnBookBtn = new JButton("Return Book");

        panel.add(addBookBtn);
        panel.add(viewBooksBtn);
        panel.add(issueBookBtn);
        panel.add(returnBookBtn);

        frame.add(panel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
