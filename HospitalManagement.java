import java.sql.*;
import java.util.*;

public class HospitalManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);
        
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");

            String insertQuery = "INSERT INTO patients VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            System.out.print("Enter patient ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();
            System.out.print("Enter patient name: ");
            ps.setString(2, sc.nextLine());
            System.out.print("Enter age: ");
            ps.setInt(3, sc.nextInt());
            sc.nextLine();
            System.out.print("Enter disease: ");
            ps.setString(4, sc.nextLine());
            System.out.print("Enter doctor name: ");
            ps.setString(5, sc.nextLine());
            ps.executeUpdate();
            System.out.println("Patient registered successfully.");

            String selectQuery = "SELECT * FROM patients";
            PreparedStatement ps2 = con.prepareStatement(selectQuery);
            ResultSet rs = ps2.executeQuery();

            System.out.println("\nAll Registered Patients:");
            while (rs.next()) {
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Patient Name: " + rs.getString("patient_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor Name: " + rs.getString("doctor_name"));
                System.out.println();
            }

            System.out.print("Enter patient ID to search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT * FROM patients WHERE patient_id = ?";
            PreparedStatement ps3 = con.prepareStatement(searchQuery);
            ps3.setInt(1, searchId);
            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                System.out.println("Patient ID: " + rs2.getInt("patient_id"));
                System.out.println("Patient Name: " + rs2.getString("patient_name"));
                System.out.println("Age: " + rs2.getInt("age"));
                System.out.println("Disease: " + rs2.getString("disease"));
                System.out.println("Doctor Name: " + rs2.getString("doctor_name"));
            } else {
                System.out.println("Patient ID not found.");
            }

            sc.nextLine();
            System.out.print("\nEnter disease name to search: ");
            String searchDisease = sc.nextLine();

            String diseaseQuery = "SELECT * FROM patients WHERE disease = ?";
            PreparedStatement ps4 = con.prepareStatement(diseaseQuery);
            ps4.setString(1, searchDisease);
            ResultSet rs3 = ps4.executeQuery();

            System.out.println("Patients with " + searchDisease + ":");
            while (rs3.next()) {
                System.out.println("Patient ID: " + rs3.getInt("patient_id"));
                System.out.println("Patient Name: " + rs3.getString("patient_name"));
                System.out.println("Age: " + rs3.getInt("age"));
                System.out.println("Doctor Name: " + rs3.getString("doctor_name"));
                System.out.println();
            }

            System.out.print("Enter patient ID to update assigned doctor: ");
            int updateId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter new doctor name: ");
            String newDoctor = sc.nextLine();

            String updateQuery = "UPDATE patients SET doctor_name = ? WHERE patient_id = ?";
            PreparedStatement ps5 = con.prepareStatement(updateQuery);
            ps5.setString(1, newDoctor);
            ps5.setInt(2, updateId);
            int updated = ps5.executeUpdate();

            if (updated > 0) {
                System.out.println("Assigned doctor updated successfully.");
            } else {
                System.out.println("Patient ID not found.");
            }

            System.out.print("Enter doctor name to view assigned patients: ");
            String docName = sc.nextLine();

            String docQuery = "SELECT * FROM patients WHERE doctor_name = ?";
            PreparedStatement ps6 = con.prepareStatement(docQuery);
            ps6.setString(1, docName);
            ResultSet rs4 = ps6.executeQuery();

            System.out.println("\nPatients assigned to Dr. " + docName + ":");
            while (rs4.next()) {
                System.out.println("Patient ID: " + rs4.getInt("patient_id"));
                System.out.println("Patient Name: " + rs4.getString("patient_name"));
                System.out.println("Age: " + rs4.getInt("age"));
                System.out.println("Disease: " + rs4.getString("disease"));
                System.out.println();
            }

            System.out.print("Enter patient ID to delete record: ");
            int deleteId = sc.nextInt();

            String deleteQuery = "DELETE FROM patients WHERE patient_id = ?";
            PreparedStatement ps7 = con.prepareStatement(deleteQuery);
            ps7.setInt(1, deleteId);
            int deleted = ps7.executeUpdate();

            if (deleted > 0) {
                System.out.println("Patient record deleted successfully.");
            } else {
                System.out.println("Patient ID not found.");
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