import java.sql.*;
import java.util.*;

public class LibraryBook {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");
            String insertQuery = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            System.out.print("Enter book ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();
            System.out.print("Enter book name: ");
            ps.setString(2, sc.nextLine());
            System.out.print("Enter author: ");
            ps.setString(3, sc.nextLine());
            System.out.print("Enter category: ");
            ps.setString(4, sc.nextLine());
            System.out.print("Enter available copies: ");
            ps.setInt(5, sc.nextInt());
            ps.executeUpdate();
            System.out.println("Book added successfully.");
            String selectQuery = "SELECT * FROM books";
            PreparedStatement ps2 = con.prepareStatement(selectQuery);
            ResultSet rs = ps2.executeQuery();
            System.out.println("All Books:");
            while (rs.next()) {
                System.out.println("Book ID: " + rs.getInt("book_id"));
                System.out.println("Book Name: " + rs.getString("book_name"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Available Copies: " + rs.getInt("available_copies"));
                System.out.println();
            }
            System.out.print("Enter book ID to search: ");
            int searchId = sc.nextInt();
            String searchQuery = "SELECT * FROM books WHERE book_id = ?";
            PreparedStatement ps3 = con.prepareStatement(searchQuery);
            ps3.setInt(1, searchId);
            ResultSet rs2 = ps3.executeQuery();
            if (rs2.next()) {
                System.out.println("Book ID: " + rs2.getInt("book_id"));
                System.out.println("Book Name: " + rs2.getString("book_name"));
                System.out.println("Author: " + rs2.getString("author"));
                System.out.println("Category: " + rs2.getString("category"));
                System.out.println("Available Copies: " + rs2.getInt("available_copies"));
            } else {
                System.out.println("Book ID not found.");
            }
            sc.nextLine();
            System.out.print("Enter author name to search: ");
            String authorName = sc.nextLine();
            String authorQuery = "SELECT * FROM books WHERE author = ?";
            PreparedStatement ps4 = con.prepareStatement(authorQuery);
            ps4.setString(1, authorName);
            ResultSet rs3 = ps4.executeQuery();
            System.out.println("Books by Author:");
            while (rs3.next()) {
                System.out.println("Book ID: " + rs3.getInt("book_id"));
                System.out.println("Book Name: " + rs3.getString("book_name"));
                System.out.println("Author: " + rs3.getString("author"));
                System.out.println("Category: " + rs3.getString("category"));
                System.out.println("Available Copies: " + rs3.getInt("available_copies"));
                System.out.println();
            }
            System.out.print("Enter category: ");
            String category = sc.nextLine();
            String categoryQuery = "SELECT * FROM books WHERE category = ?";
            PreparedStatement ps5 = con.prepareStatement(categoryQuery);
            ps5.setString(1, category);
            ResultSet rs4 = ps5.executeQuery();
            System.out.println("Books in Category:");
            while (rs4.next()) {
                System.out.println("Book ID: " + rs4.getInt("book_id"));
                System.out.println("Book Name: " + rs4.getString("book_name"));
                System.out.println("Author: " + rs4.getString("author"));
                System.out.println("Available Copies: " + rs4.getInt("available_copies"));
                System.out.println();
            }
            System.out.print("Enter book ID to update available copies: ");
            int updateId = sc.nextInt();
            System.out.print("Enter new available copies: ");
            int newCopies = sc.nextInt();
            String updateQuery = "UPDATE books SET available_copies = ? WHERE book_id = ?";
            PreparedStatement ps6 = con.prepareStatement(updateQuery);
            ps6.setInt(1, newCopies);
            ps6.setInt(2, updateId);
            int updated = ps6.executeUpdate();
            if (updated > 0) {
                System.out.println("Available copies updated successfully.");
            } else {
                System.out.println("Book ID not found.");
            }
            String zeroQuery = "SELECT * FROM books WHERE available_copies = 0";
            PreparedStatement ps7 = con.prepareStatement(zeroQuery);
            ResultSet rs5 = ps7.executeQuery();
            System.out.println("Books with Zero Available Copies:");
            while (rs5.next()) {
                System.out.println("Book ID: " + rs5.getInt("book_id"));
                System.out.println("Book Name: " + rs5.getString("book_name"));
                System.out.println("Author: " + rs5.getString("author"));
                System.out.println("Category: " + rs5.getString("category"));
                System.out.println();
            }
            rs.close();
            rs2.close();
            rs3.close();
            rs4.close();
            rs5.close();
            ps.close();
            ps2.close();
            ps3.close();
            ps4.close();
            ps5.close();
            ps6.close();
            ps7.close();
            con.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}