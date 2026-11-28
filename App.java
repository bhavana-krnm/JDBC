import java.sql.*;
class App{
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/stud_db";
        String username="root";
        String password="mysql@123Karanam";
        try{
        Connection con=DriverManager.getConnection(url,username,password);
        System.out.println("Database Connected !!!!!!");

        String query="insert into students values(?,?,?,?)";
        
        PreparedStatement ps = con.prepareStatement(query); 
            ps.setInt(1, 121);
            ps.setString(2, "dinesh");
            ps.setString(3, "CAI");
            ps.setInt(4, 20);
            ps.executeUpdate();
        }
        catch(Exception e){
            System.out.println("Error !!!!!!");
        }
    } 
}

