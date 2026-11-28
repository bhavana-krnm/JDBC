import java.sql.*;

public class EmployeeService {

    EmployeeDAO dao=new EmployeeDAO();

    public void viewAllEmployees()throws Exception{
        Connection con=DBConnection.getConnection();

        ResultSet rs=dao.viewEmployees(con);

        while(rs.next()){
            System.out.println("ID: "+rs.getLong("id"));
            System.out.println("Name: "+rs.getString("name"));
            System.out.println("Department: "+rs.getString("dept"));
            System.out.println("Salary: "+rs.getDouble("salary"));
        }

        con.close();
    }

    public void searchEmployee(long id)throws Exception{
        Connection con=DBConnection.getConnection();

        ResultSet rs=dao.searchEmployee(con,id);

        if(rs.next()){
            System.out.println("ID: "+rs.getLong("id"));
            System.out.println("Name: "+rs.getString("name"));
            System.out.println("Department: "+rs.getString("dept"));
            System.out.println("Salary: "+rs.getDouble("salary"));
        }
        else{
            System.out.println("Employee Not Found");
        }

        con.close();
    }

    public void displayDepartment(String dept)throws Exception{
        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(
        "SELECT * FROM employee WHERE dept=?");

        ps.setString(1,dept);

        ResultSet rs=ps.executeQuery();

        while(rs.next()){
            System.out.println(rs.getLong("id")+" "+rs.getString("name"));
        }

        con.close();
    }

    public void highestSalary()throws Exception{
        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(
        "SELECT * FROM employee WHERE salary=(SELECT MAX(salary) FROM employee)");

        ResultSet rs=ps.executeQuery();

        while(rs.next()){
            System.out.println("Name: "+rs.getString("name"));
            System.out.println("Salary: "+rs.getDouble("salary"));
        }

        con.close();
    }

    public void averageSalary()throws Exception{
        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(
        "SELECT AVG(salary) avgSalary FROM employee");

        ResultSet rs=ps.executeQuery();

        if(rs.next()){
            System.out.println("Average Salary: "+rs.getDouble("avgSalary"));
        }

        con.close();
    }
}