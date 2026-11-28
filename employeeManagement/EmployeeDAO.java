import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e)throws Exception{
        Connection con=DBConnection.getConnection();

        String query="INSERT INTO employee(name,dept,salary) VALUES(?,?,?)";
        PreparedStatement ps=con.prepareStatement(query);

        ps.setString(1,e.name);
        ps.setString(2,e.dept);
        ps.setDouble(3,e.salary);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public ResultSet viewEmployees(Connection con)throws Exception{
        PreparedStatement ps=con.prepareStatement("SELECT * FROM employee");
        return ps.executeQuery();
    }

    public ResultSet searchEmployee(Connection con,long id)throws Exception{
        PreparedStatement ps=con.prepareStatement("SELECT * FROM employee WHERE id=?");
        ps.setLong(1,id);
        return ps.executeQuery();
    }

    public void updateEmployee(long id,String name,String dept)throws Exception{
        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(
        "UPDATE employee SET name=?,dept=? WHERE id=?");

        ps.setString(1,name);
        ps.setString(2,dept);
        ps.setLong(3,id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public void updateSalary(long id,double salary)throws Exception{
        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(
        "UPDATE employee SET salary=? WHERE id=?");

        ps.setDouble(1,salary);
        ps.setLong(2,id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public void deleteEmployee(long id)throws Exception{
        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(
        "DELETE FROM employee WHERE id=?");

        ps.setLong(1,id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}