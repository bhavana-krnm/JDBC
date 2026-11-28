import java.sql.*;
import java.util.*;

public class EmployeeSalaryUpdate {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected!");

            String insertQuery = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);

            ps.setInt(1, 301);
            ps.setString(2, "Bhanaa");
            ps.setString(3, "Software");
            ps.setInt(4, 340000);
            ps.setString(5, "IT");
            ps.executeUpdate();

            ps.setInt(1, 302);
            ps.setString(2, "Ravi");
            ps.setString(3, "Developer");
            ps.setInt(4, 450000);
            ps.setString(5, "CSE");
            ps.executeUpdate();

            ps.setInt(1, 303);
            ps.setString(2, "Suma");
            ps.setString(3, "Tester");
            ps.setInt(4, 320000);
            ps.setString(5, "ECE");
            ps.executeUpdate();

            ps.setInt(1, 304);
            ps.setString(2, "Cherry");
            ps.setString(3, "Hardware");
            ps.setInt(4, 400000);
            ps.setString(5, "EEE");
            ps.executeUpdate();

            ps.setInt(1, 305);
            ps.setString(2, "Kiran");
            ps.setString(3, "Manager");
            ps.setInt(4, 500000);
            ps.setString(5, "IT");
            ps.executeUpdate();

            System.out.println("Employee records inserted.");

            String selectQuery = "SELECT * FROM employees";
            PreparedStatement ps2 = con.prepareStatement(selectQuery);
            ResultSet rs = ps2.executeQuery();

            System.out.println("All Employee Details:");
            while (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getInt("salary"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println();
            }

            System.out.print("Enter employee ID: ");
            int empId = sc.nextInt();

            System.out.print("Enter new salary: ");
            int newSalary = sc.nextInt();

            String updateQuery = "UPDATE employees SET salary = ? WHERE employee_id = ?";
            PreparedStatement ps3 = con.prepareStatement(updateQuery);
            ps3.setInt(1, newSalary);
            ps3.setInt(2, empId);

            int updated = ps3.executeUpdate();

            if (updated > 0) {
                System.out.println("Salary updated successfully.");

                String searchQuery = "SELECT * FROM employees WHERE employee_id = ?";
                PreparedStatement ps4 = con.prepareStatement(searchQuery);
                ps4.setInt(1, empId);
                ResultSet rs2 = ps4.executeQuery();

                if (rs2.next()) {
                    System.out.println("Updated Employee Information:");
                    System.out.println("Employee ID: " + rs2.getInt("employee_id"));
                    System.out.println("Name: " + rs2.getString("employee_name"));
                    System.out.println("Designation: " + rs2.getString("designation"));
                    System.out.println("Salary: " + rs2.getInt("salary"));
                    System.out.println("Department: " + rs2.getString("department"));
                }

                rs2.close();
                ps4.close();
            } else {
                System.out.println("Employee ID does not exist.");
            }

            rs.close();
            ps.close();
            ps2.close();
            ps3.close();
            con.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}