import java.sql.*;
import java.util.Scanner;

class StudentAttendance{
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/college_db";
        String username="root";
        String password="mysql@123Karanam";

        Scanner sc=new Scanner(System.in);

        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Database Connected !!!!!!");

            String insertQuery="INSERT INTO attendance VALUES(?,?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(insertQuery);

            ps.setInt(1,7);
            ps.setInt(2,107);
            ps.setString(3,"Bhavana");
            ps.setInt(4,100);
            ps.setInt(5,80);
            ps.setDouble(6,80.0);

            ps.executeUpdate();

            System.out.println("Attendance inserted successfully!");

            System.out.println("All Attendance Records:");

            String displayQuery="SELECT * FROM attendance";
            PreparedStatement ps1=con.prepareStatement(displayQuery);

            ResultSet rs1=ps1.executeQuery();

            while(rs1.next()){
                System.out.println("Attendance ID: "+rs1.getInt("attendance_id"));
                System.out.println("Student ID: "+rs1.getInt("student_id"));
                System.out.println("Student Name: "+rs1.getString("student_name"));
                System.out.println("Total Classes: "+rs1.getInt("total_classes"));
                System.out.println("Attended Classes: "+rs1.getInt("attended_classes"));
                System.out.println("Attendance Percentage: "+rs1.getDouble("attendance_percentage"));
            }

            System.out.print("Enter Student ID: ");
            int studentId=sc.nextInt();

            String searchQuery="SELECT * FROM attendance WHERE student_id=?";
            PreparedStatement ps2=con.prepareStatement(searchQuery);

            ps2.setInt(1,studentId);

            ResultSet rs2=ps2.executeQuery();

            if(rs2.next()){
                double percentage=(rs2.getInt("attended_classes")*100.0)/rs2.getInt("total_classes");

                System.out.println("Student ID: "+rs2.getInt("student_id"));
                System.out.println("Student Name: "+rs2.getString("student_name"));
                System.out.println("Attendance Percentage: "+percentage);
            }else{
                System.out.println("Student not found.");
            }

            System.out.print("Enter Student ID to Update Attendance: ");
            int updateId=sc.nextInt();

            System.out.print("Enter Attendance for New Class (1-Present, 0-Absent): ");
            int attended=sc.nextInt();

            String updateQuery="UPDATE attendance SET attended_classes=attended_classes+?,total_classes=total_classes+1 WHERE student_id=?";

            PreparedStatement ps3=con.prepareStatement(updateQuery);

            ps3.setInt(1,attended);
            ps3.setInt(2,updateId);

            int rows=ps3.executeUpdate();

            if(rows>0){
                System.out.println("Attendance Updated Successfully!");
            }else{
                System.out.println("Student ID not found.");
            }

            System.out.println("Students Below 75% Attendance:");

            String lowQuery="SELECT * FROM attendance WHERE attendance_percentage<75";
            PreparedStatement ps4=con.prepareStatement(lowQuery);

            ResultSet rs4=ps4.executeQuery();

            while(rs4.next()){
                System.out.println("Student ID: "+rs4.getInt("student_id"));
                System.out.println("Student Name: "+rs4.getString("student_name"));
                System.out.println("Attendance Percentage: "+rs4.getDouble("attendance_percentage"));
            }

            System.out.println("Students Above 90% Attendance:");

            String highQuery="SELECT * FROM attendance WHERE attendance_percentage>90";
            PreparedStatement ps5=con.prepareStatement(highQuery);

            ResultSet rs5=ps5.executeQuery();

            while(rs5.next()){
                System.out.println("Student ID: "+rs5.getInt("student_id"));
                System.out.println("Student Name: "+rs5.getString("student_name"));
                System.out.println("Attendance Percentage: "+rs5.getDouble("attendance_percentage"));
            }

            rs1.close();
            rs2.close();
            rs4.close();
            rs5.close();

            ps.close();
            ps1.close();
            ps2.close();
            ps3.close();
            ps4.close();
            ps5.close();

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
        sc.close();
    }
}