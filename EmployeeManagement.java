import java.sql.*;
import java.util.*;

public class EmployeeManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            String insertQuery = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setDouble(4, salary);
            ps.setString(5, department);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee inserted successfully!");
            }

            System.out.println("All Employees:");

            String selectQuery = "SELECT * FROM employees";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);

            while (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Employee Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("-------------------------");
            }

            System.out.print("\nEnter Employee ID to Search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT employee_name, designation, salary FROM employees WHERE employee_id = ?";

            PreparedStatement ps2 = con.prepareStatement(searchQuery);
            ps2.setInt(1, searchId);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("\nEmployee Found:");
                System.out.println("Employee Name: " + rs2.getString("employee_name"));
                System.out.println("Designation: " + rs2.getString("designation"));
                System.out.println("Salary: " + rs2.getDouble("salary"));
            } else {
                System.out.println("Employee ID does not exist.");
            }

            rs2.close();
            ps2.close();
            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error !!!!!!");
        }

        sc.close();
    }
}