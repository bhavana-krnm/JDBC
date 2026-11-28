import java.sql.*;
import java.util.Scanner;

class EmployeeDepartment{
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/companydb";
        String username="root";
        String password="mysql@123Karanam";
        Scanner sc=new Scanner(System.in);
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Database Connected !!!!!!");
            System.out.print("Enter Department ID: ");
            int depId=sc.nextInt();
            String query="SELECT * FROM employees WHERE dep_id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,depId);
            ResultSet rs=ps.executeQuery();
            boolean found=false;
            System.out.println("Employees in Department "+depId+":");
            while(rs.next()){
                found=true;
                System.out.println("Employee ID: "+rs.getInt("emp_id"));
                System.out.println("Employee Name: "+rs.getString("emp_name"));
                System.out.println("Salary: "+rs.getDouble("salary"));
            }
            if(!found){
                System.out.println("No employees found in this department.");
            }
            System.out.println("Employee Count Department Wise:");
            String countQuery="SELECT dep_id,COUNT(*) AS total FROM employees GROUP BY dep_id";
            PreparedStatement ps2=con.prepareStatement(countQuery);
            ResultSet rs2=ps2.executeQuery();
            while(rs2.next()){
                System.out.println("Department ID: "+rs2.getInt("dep_id"));
                System.out.println("Total Employees: "+rs2.getInt("total"));
            }
            System.out.println("Average Salary of Employees:");
            String avgQuery="SELECT AVG(salary) AS avg_salary FROM employees";
            PreparedStatement ps3=con.prepareStatement(avgQuery);
            ResultSet rs3=ps3.executeQuery();
            if(rs3.next()){
                System.out.println("Average Salary: "+rs3.getDouble("avg_salary"));
            }            rs.close();
            rs2.close();
            rs3.close();
            ps.close();
            ps2.close();
            ps3.close();
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
        sc.close();
    }
}