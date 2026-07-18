import java.sql.*;

public class EmployeeJDBC {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String user = "root";
        String password ="Root@12345"; // Replace with your MySQL password

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL successfully!");

            // Insert a record
            String sql = "INSERT INTO EMPLOYEE(EMPno, EMPname, EMPsalary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 101);
            ps.setString(2, "Alice");
            ps.setDouble(3, 50000.00);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee record inserted successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
