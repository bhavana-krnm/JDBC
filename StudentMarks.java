import java.sql.*;
import java.util.*;

public class StudentMarks {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");

            String query = "INSERT INTO student_marks VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, 2);
            ps.setInt(2, 102);
            ps.setString(3, "Maths");
            ps.setInt(4, 90);
            ps.setString(5, "Pass");
            ps.executeUpdate();

            String selectQuery = "SELECT * FROM student_marks";
            PreparedStatement ps2 = con.prepareStatement(selectQuery);
            ResultSet rs = ps2.executeQuery();

            System.out.println("All Student Marks:");
            while (rs.next()) {
                System.out.println("Mark ID: " + rs.getInt("mark_id"));
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("Result: " + rs.getString("result"));
                System.out.println();
            }

            System.out.print("Enter student ID to search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT * FROM student_marks WHERE student_id = ?";
            PreparedStatement ps3 = con.prepareStatement(searchQuery);
            ps3.setInt(1, searchId);
            ResultSet rs2 = ps3.executeQuery();

            while (rs2.next()) {
                System.out.println("Mark ID: " + rs2.getInt("mark_id"));
                System.out.println("Student ID: " + rs2.getInt("student_id"));
                System.out.println("Subject: " + rs2.getString("subject"));
                System.out.println("Marks: " + rs2.getInt("marks"));
                System.out.println("Result: " + rs2.getString("result"));
                System.out.println();
            }

            String aboveQuery = "SELECT * FROM student_marks WHERE marks > 80";
            PreparedStatement ps4 = con.prepareStatement(aboveQuery);
            ResultSet rs3 = ps4.executeQuery();

            System.out.println("Students who scored more than 80:");
            while (rs3.next()) {
                System.out.println("Student ID: " + rs3.getInt("student_id"));
                System.out.println("Subject: " + rs3.getString("subject"));
                System.out.println("Marks: " + rs3.getInt("marks"));
                System.out.println();
            }

            String failedQuery = "SELECT * FROM student_marks WHERE marks < 35";
            PreparedStatement ps5 = con.prepareStatement(failedQuery);
            ResultSet rs4 = ps5.executeQuery();

            System.out.println("Students who failed:");
            while (rs4.next()) {
                System.out.println("Student ID: " + rs4.getInt("student_id"));
                System.out.println("Subject: " + rs4.getString("subject"));
                System.out.println("Marks: " + rs4.getInt("marks"));
                System.out.println();
            }

            System.out.print("Enter student ID to update marks: ");
            int updateId = sc.nextInt();
            System.out.print("Enter new marks: ");
            int newMarks = sc.nextInt();

            String updateQuery = "UPDATE student_marks SET marks = ? WHERE student_id = ?";
            PreparedStatement ps6 = con.prepareStatement(updateQuery);
            ps6.setInt(1, newMarks);
            ps6.setInt(2, updateId);
            int updated = ps6.executeUpdate();

            if (updated > 0) {
                System.out.println("Marks updated successfully.");
            } else {
                System.out.println("Student ID not found.");
            }

            String highestQuery = "SELECT MAX(marks) AS highest_marks FROM student_marks";
            PreparedStatement ps7 = con.prepareStatement(highestQuery);
            ResultSet rs5 = ps7.executeQuery();

            if (rs5.next()) {
                System.out.println("Highest marks: " + rs5.getInt("highest_marks"));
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