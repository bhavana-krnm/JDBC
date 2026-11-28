import java.sql.*;
import java.util.Scanner;

class ElectricityBill {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");
            String insertQuery = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setInt(1, 106);
            ps.setString(2, "Bhanaa");
            ps.setInt(3, 220);
            ps.setDouble(4, 1650.00);
            ps.setString(5, "Unpaid");
            ps.executeUpdate();
            System.out.println("Bill inserted successfully!");
            System.out.println("All Electricity Bills:");
            String displayQuery = "SELECT * FROM electricity_bills";
            PreparedStatement ps1 = con.prepareStatement(displayQuery);
            ResultSet rs1 = ps1.executeQuery();
            while(rs1.next()){
                System.out.println(
                    rs1.getInt("bill_id")+" "+
                    rs1.getString("customer_name")+" "+
                    rs1.getInt("units_consumed")+" "+
                    rs1.getDouble("amount")+" "+
                    rs1.getString("payment_status"));
            }
            System.out.print("\nEnter Bill ID to Search: ");
            int billId = sc.nextInt();
            String searchQuery = "SELECT * FROM electricity_bills WHERE bill_id=?";
            PreparedStatement ps2 = con.prepareStatement(searchQuery);
            ps2.setInt(1,billId);
            ResultSet rs2 = ps2.executeQuery();
            if(rs2.next()){
                System.out.println("Bill Found:");
                System.out.println("Customer Name: "+rs2.getString("customer_name"));
                System.out.println("Units: "+rs2.getInt("units_consumed"));
                System.out.println("Amount: "+rs2.getDouble("amount"));
                System.out.println("Status: "+rs2.getString("payment_status"));
            }else{
                System.out.println("Bill not found.");
            }
            System.out.println("\nUnpaid Bills:");
            String unpaidQuery =
                    "SELECT * FROM electricity_bills WHERE payment_status='Unpaid'";
            PreparedStatement ps3 = con.prepareStatement(unpaidQuery);
            ResultSet rs3 = ps3.executeQuery();
            while(rs3.next()){
                System.out.println(
                    rs3.getInt("bill_id")+" "+
                    rs3.getString("customer_name")+" "+
                    rs3.getDouble("amount"));
            }
            System.out.println("\nCustomers Consuming More Than 200 Units:");
            String unitsQuery =
                    "SELECT * FROM electricity_bills WHERE units_consumed > 200";
            PreparedStatement ps4 = con.prepareStatement(unitsQuery);
            ResultSet rs4 = ps4.executeQuery();
            while(rs4.next()){
                System.out.println(
                    rs4.getString("customer_name")+" "+
                    rs4.getInt("units_consumed"));
            }
            System.out.print("\nEnter Bill ID to Update Payment Status: ");
            int updateId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter New Status (Paid/Unpaid): ");
            String status = sc.nextLine();
            String updateQuery = "UPDATE electricity_bills SET payment_status=? WHERE bill_id=?";
            PreparedStatement ps5 = con.prepareStatement(updateQuery);
            ps5.setString(1,status);
            ps5.setInt(2,updateId);
            int rows = ps5.executeUpdate();
            if(rows > 0){
                System.out.println("Payment Status Updated Successfully!");
            }else{
                System.out.println("Bill ID not found.");
            }
            System.out.println("\nTotal Amount of Unpaid Bills:");
            String totalQuery =
                    "SELECT SUM(amount) AS total_amount FROM electricity_bills WHERE payment_status='Unpaid'";
            PreparedStatement ps6 = con.prepareStatement(totalQuery);
            ResultSet rs6 = ps6.executeQuery();
            if(rs6.next()){
                System.out.println("Total Unpaid Amount: "+rs6.getDouble("total_amount"));
            }
            rs1.close();
            rs2.close();
            rs3.close();
            rs4.close();
            rs6.close();
            ps.close();
            ps1.close();
            ps2.close();
            ps3.close();
            ps4.close();
            ps5.close();
            ps6.close();
            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}