import java.sql.*;
import java.util.Scanner;

class DeleteStudentRecord {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");
            System.out.println("Student Records:");
            String Query = "SELECT * FROM student";
            PreparedStatement ps1 = con.prepareStatement(Query);
            ResultSet rs1 = ps1.executeQuery();
            while(rs1.next()) {
                System.out.println(
                    rs1.getInt("student_id")+" "+
                    rs1.getString("student_name")+" "+
                    rs1.getString("course")
                );
            }
            System.out.print("Enter Student ID to Delete: ");
            int studentId = sc.nextInt();
            String deleteQuery = "DELETE FROM student WHERE student_id = ?";
            PreparedStatement ps2 = con.prepareStatement(deleteQuery);
            ps2.setInt(1, studentId);
            int rows = ps2.executeUpdate();
            if(rows > 0) {
                System.out.println("Student record deleted successfully!");
            } else {
                System.out.println("No record deleted.");
            }
            System.out.println("Remaining Students:");
            ResultSet rs2 = ps1.executeQuery();
            while(rs2.next()) {
                System.out.println(
                    rs2.getInt("student_id")+" "+
                    rs2.getString("student_name")+" "+
                    rs2.getString("course")
                );
            }
            rs1.close();
            rs2.close();
            ps1.close();
            ps2.close();
            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}