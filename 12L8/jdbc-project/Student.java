import java.sql.*;

public class Student {

    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "password";

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS student(id INT PRIMARY KEY,name VARCHAR(50),branch VARCHAR(50))");

            st.executeUpdate(
                    "INSERT INTO student VALUES(101,'Rahul','CSE')");

            ResultSet rs =
                    st.executeQuery("SELECT * FROM student");

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                        rs.getString("name")+" "+
                        rs.getString("branch"));
            }

            con.close();

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

}
