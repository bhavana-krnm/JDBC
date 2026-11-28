import java.sql.*;
import java.util.*;

public class OrderManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);
        
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");

            String insertQuery = "INSERT INTO orders VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            System.out.print("Enter order ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();
            System.out.print("Enter customer name: ");
            ps.setString(2, sc.nextLine());
            System.out.print("Enter product name: ");
            ps.setString(3, sc.nextLine());
            System.out.print("Enter quantity: ");
            ps.setInt(4, sc.nextInt());
            System.out.print("Enter total amount: ");
            ps.setDouble(5, sc.nextDouble());
            sc.nextLine();
            System.out.print("Enter order status (e.g., Pending, Shipped, Delivered, Cancelled): ");
            ps.setString(6, sc.nextLine());
            ps.executeUpdate();
            System.out.println("Order added successfully.");

            String selectQuery = "SELECT * FROM orders";
            PreparedStatement ps2 = con.prepareStatement(selectQuery);
            ResultSet rs = ps2.executeQuery();

            System.out.println("\nAll Orders:");
            while (rs.next()) {
                System.out.println("Order ID: " + rs.getInt("order_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
                System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                System.out.println("Order Status: " + rs.getString("order_status"));
                System.out.println();
            }

            System.out.print("Enter order ID to search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT * FROM orders WHERE order_id = ?";
            PreparedStatement ps3 = con.prepareStatement(searchQuery);
            ps3.setInt(1, searchId);
            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                System.out.println("Order ID: " + rs2.getInt("order_id"));
                System.out.println("Customer Name: " + rs2.getString("customer_name"));
                System.out.println("Product Name: " + rs2.getString("product_name"));
                System.out.println("Quantity: " + rs2.getInt("quantity"));
                System.out.println("Total Amount: " + rs2.getDouble("total_amount"));
                System.out.println("Order Status: " + rs2.getString("order_status"));
            } else {
                System.out.println("Order ID not found.");
            }

            sc.nextLine();
            System.out.print("\nEnter customer name to search: ");
            String custName = sc.nextLine();

            String custQuery = "SELECT * FROM orders WHERE customer_name = ?";
            PreparedStatement ps4 = con.prepareStatement(custQuery);
            ps4.setString(1, custName);
            ResultSet rs3 = ps4.executeQuery();

            System.out.println("Orders for " + custName + ":");
            while (rs3.next()) {
                System.out.println("Order ID: " + rs3.getInt("order_id"));
                System.out.println("Product Name: " + rs3.getString("product_name"));
                System.out.println("Quantity: " + rs3.getInt("quantity"));
                System.out.println("Total Amount: " + rs3.getDouble("total_amount"));
                System.out.println("Order Status: " + rs3.getString("order_status"));
                System.out.println();
            }

            System.out.print("Enter order ID to update status: ");
            int updateId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter new order status: ");
            String newStatus = sc.nextLine();

            String updateQuery = "UPDATE orders SET order_status = ? WHERE order_id = ?";
            PreparedStatement ps5 = con.prepareStatement(updateQuery);
            ps5.setString(1, newStatus);
            ps5.setInt(2, updateId);
            int updated = ps5.executeUpdate();

            if (updated > 0) {
                System.out.println("Order status updated successfully.");
            } else {
                System.out.println("Order ID not found.");
            }

            String pendingQuery = "SELECT * FROM orders WHERE order_status = 'Pending'";
            PreparedStatement ps6 = con.prepareStatement(pendingQuery);
            ResultSet rs4 = ps6.executeQuery();

            System.out.println("\nPending Orders:");
            while (rs4.next()) {
                System.out.println("Order ID: " + rs4.getInt("order_id"));
                System.out.println("Customer Name: " + rs4.getString("customer_name"));
                System.out.println("Product Name: " + rs4.getString("product_name"));
                System.out.println("Quantity: " + rs4.getInt("quantity"));
                System.out.println("Total Amount: " + rs4.getDouble("total_amount"));
                System.out.println();
            }

            System.out.print("Enter order ID of the cancelled order to delete: ");
            int deleteId = sc.nextInt();

            String deleteQuery = "DELETE FROM orders WHERE order_id = ? AND order_status = 'Cancelled'";
            PreparedStatement ps7 = con.prepareStatement(deleteQuery);
            ps7.setInt(1, deleteId);
            int deleted = ps7.executeUpdate();

            if (deleted > 0) {
                System.out.println("Cancelled order deleted successfully.");
            } else {
                System.out.println("Order not found or status is not 'Cancelled'.");
            }

            rs.close();
            rs2.close();
            rs3.close();
            rs4.close();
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