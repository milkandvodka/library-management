package com.library;

import java.sql.*;

public class DBHelper {
    private static final String URL = "jdbc:sqlite:library.db";

    public static void initializeDatabase() {
        String bookTable = "CREATE TABLE IF NOT EXISTS books (" +
                "id TEXT PRIMARY KEY, " +
                "title TEXT NOT NULL, " +
                "author TEXT NOT NULL, " +
                "isAvailable INTEGER NOT NULL" +
                ");";

        String issueTable = "CREATE TABLE IF NOT EXISTS issued_books (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "book_id TEXT NOT NULL, " +
                "student_name TEXT NOT NULL, " +
                "issue_date TEXT NOT NULL, " +
                "return_date TEXT, " +
                "FOREIGN KEY(book_id) REFERENCES books(id)" +
                ");";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute(bookTable);
            stmt.execute(issueTable);

            System.out.println("Database initialized");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Insert book
    public static void insertBook(String id, String title, String author) {
        String sql = "INSERT INTO books(id, title, author, isAvailable) VALUES(?, ?, ?, 1)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.setString(2, title);
            stmt.setString(3, author);
            stmt.executeUpdate();
            System.out.println("Book added: " + title + " by " + author);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Issue a book
    public static boolean issueBook(String bookId, String studentName, String issueDate) {
        String checkSql = "SELECT isAvailable FROM books WHERE id = ?";
        String updateSql = "UPDATE books SET isAvailable = 0 WHERE id = ?";
        String insertSql = "INSERT INTO issued_books(book_id, student_name, issue_date) VALUES(?,?,?)";

        try (Connection conn = DriverManager.getConnection(URL)) {
            conn.setAutoCommit(false);

            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, bookId);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt("isAvailable") == 0) {
                    return false;
                }
            }

            try (PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                 PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {

                updateStmt.setString(1, bookId);
                updateStmt.executeUpdate();

                insertStmt.setString(1, bookId);
                insertStmt.setString(2, studentName);
                insertStmt.setString(3, issueDate);
                insertStmt.executeUpdate();

                conn.commit();
                return true;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Return a book
    public static boolean returnBook(String bookId, String returnDate) {
        String updateBook = "UPDATE books SET isAvailable = 1 WHERE id = ?";
        String updateIssued = "UPDATE issued_books SET return_date = ? WHERE book_id = ? AND return_date IS NULL";

        try (Connection conn = DriverManager.getConnection(URL)) {
            conn.setAutoCommit(false);

            try (PreparedStatement updateBookStmt = conn.prepareStatement(updateBook);
                 PreparedStatement updateIssuedStmt = conn.prepareStatement(updateIssued)) {

                updateBookStmt.setString(1, bookId);
                updateBookStmt.executeUpdate();

                updateIssuedStmt.setString(1, returnDate);
                updateIssuedStmt.setString(2, bookId);
                int rows = updateIssuedStmt.executeUpdate();

                conn.commit();
                return rows > 0;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public static java.util.List<String[]> searchBooks(String keyword) {
        java.util.List<String[]> books = new java.util.ArrayList<>();
        String sql = "SELECT * FROM books WHERE id LIKE ? OR title LIKE ? OR author LIKE ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String likeKeyword = "%" + keyword + "%";
            stmt.setString(1, likeKeyword);
            stmt.setString(2, likeKeyword);
            stmt.setString(3, likeKeyword);

            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String title = rs.getString("title");
                    String author = rs.getString("author");
                    String available = rs.getInt("isAvailable") == 1 ? "Yes" : "No";

                    books.add(new String[]{id, title, author, available});
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }


    public static java.util.List<String[]> getAllBooks() {
        java.util.List<String[]> books = new java.util.ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String available = rs.getInt("isAvailable") == 1 ? "Yes" : "No";

                books.add(new String[]{id, title, author, available});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

}
