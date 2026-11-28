import java.sql.*;
import java.util.*;

public class ProductManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            String insertQuery = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product inserted successfully!");
            }

            System.out.println("\nAll Products:");

            String selectQuery = "SELECT * FROM products";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock Quantity: " + rs.getInt("stock_quantity"));
                System.out.println("-------------------------");
            }

            System.out.print("\nEnter Product ID to Search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT * FROM products WHERE product_id = ?";

            PreparedStatement ps2 = con.prepareStatement(searchQuery);
            ps2.setInt(1, searchId);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("\nProduct Found:");
                System.out.println("Product Name: " + rs2.getString("product_name"));
                System.out.println("Category: " + rs2.getString("category"));
                System.out.println("Price: " + rs2.getDouble("price"));
                System.out.println("Stock Quantity: " + rs2.getInt("stock_quantity"));
            } else {
                System.out.println("Product ID does not exist.");
            }

            sc.nextLine();

            System.out.print("\nEnter Category to Search: ");
            String searchCategory = sc.nextLine();

            String categoryQuery = "SELECT * FROM products WHERE category = ?";

            PreparedStatement ps3 = con.prepareStatement(categoryQuery);
            ps3.setString(1, searchCategory);

            ResultSet rs3 = ps3.executeQuery();

            System.out.println("\nProducts in Category " + searchCategory + ":");

            while (rs3.next()) {
                System.out.println(rs3.getInt("product_id") + " " +
                    rs3.getString("product_name") + " " +
                    rs3.getDouble("price") + " " +
                    rs3.getInt("stock_quantity"));
            }

            String stockQuery = "SELECT * FROM products WHERE stock_quantity < 10";

            Statement st2 = con.createStatement();
            ResultSet rs4 = st2.executeQuery(stockQuery);

            System.out.println("\nProducts with Stock Below 10:");

            while (rs4.next()) {
                System.out.println(rs4.getInt("product_id") + " " +
                    rs4.getString("product_name") + " " +
                    rs4.getInt("stock_quantity"));
            }

            String countQuery = "SELECT COUNT(*) FROM products";

            Statement st3 = con.createStatement();
            ResultSet rs5 = st3.executeQuery(countQuery);

            if (rs5.next()) {
                System.out.println("\nTotal Number of Products: " + rs5.getInt(1));
            }

            rs5.close();
            st3.close();
            rs4.close();
            st2.close();
            rs3.close();
            ps3.close();
            rs2.close();
            ps2.close();
            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}