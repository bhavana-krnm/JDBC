import java.sql.*;
import java.util.Scanner;

class ProductPriceRange {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/compadb";
        String username = "root";
        String password = "mysql@123Karanam";

        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");
            System.out.print("Enter Minimum Price: ");
            double minPrice = sc.nextDouble();
            System.out.print("Enter Maximum Price: ");
            double maxPrice = sc.nextDouble();
            String query = "SELECT product_name, price FROM product WHERE price BETWEEN ? AND ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);
            ResultSet rs = ps.executeQuery();
            boolean found = false;
            System.out.println("Products in Price Range:");
            while(rs.next()) {
                found = true;
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println(" Price: " + rs.getDouble("price"));
            }
            if(!found) {
                System.out.println("No products are available in this price range.");
            }
            rs.close();
            ps.close();
            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}