package org.example.modelviewcontroller.model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

   

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASSWORD);
        } catch (SQLException e) {
            System.err.println("Failed to connect to the database!");
            e.printStackTrace();
            return null;
        }
    }

    public static void initializeDatabase() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS articles (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "title VARCHAR(512) NOT NULL," +
                "authors VARCHAR(512)," +
                "publication_info VARCHAR(512)," +
                "link VARCHAR(1024)," +
                "cited_by INT" +
                ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            if (conn != null) {
                stmt.execute(createTableSQL);
                System.out.println("Database initialized. 'articles' table is ready.");
            }
        } catch (SQLException e) {
            System.err.println("Error initializing database or creating table.");
            e.printStackTrace();
        }
    }

    public static void insertArticle(Article article) {
        String insertSQL = "INSERT INTO articles (title, authors, publication_info, link, cited_by) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            if (conn == null) {
                System.err.println("Cannot insert article, database connection is null.");
                return;
            }

            pstmt.setString(1, article.title());
            pstmt.setString(2, article.authors());
            pstmt.setString(3, article.publication());
            pstmt.setString(4, article.link());

            if (article.citedBy() != null && article.citedBy().value() != null) {
                pstmt.setInt(5, article.citedBy().value());
            } else {
                pstmt.setNull(5, java.sql.Types.INTEGER);
            }

            pstmt.executeUpdate();
            System.out.println("Successfully inserted article: " + article.title());

        } catch (SQLException e) {
            System.err.println("Error inserting article into the database.");
            e.printStackTrace();
        }
    }
}

