import java.sql.*;

public class GE {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/government_db";
        String user = "root";
        String password = "root123";   // Change if your password is different

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to Database
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully.");

            // Create Table
            String createTable = "CREATE TABLE IF NOT EXISTS governmentEmployee("
                    + "governmentEmployeeNumber INT PRIMARY KEY,"
                    + "governmentEmployeeName VARCHAR(50),"
                    + "service VARCHAR(50),"
                    + "funds DOUBLE)";

            Statement st = con.createStatement();
            st.executeUpdate(createTable);
            System.out.println("Table Created Successfully.");

            // Insert Records
            String insertSQL = "INSERT INTO governmentEmployee VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);

            // Record 1
            ps.setInt(1, 201);
            ps.setString(2, "Sumiya");
            ps.setString(3, "Police");
            ps.setDouble(4, 50000);
            ps.executeUpdate();

            // Record 2
            ps.setInt(1, 202);
            ps.setString(2, "Sanjay");
            ps.setString(3, "Health");
            ps.setDouble(4, 62000);
            ps.executeUpdate();

            // Record 3
            ps.setInt(1, 203);
            ps.setString(2, "Harshitha");
            ps.setString(3, "Education");
            ps.setDouble(4, 45000);
            ps.executeUpdate();

            // Record 4
            ps.setInt(1, 204);
            ps.setString(2, "Nagasri");
            ps.setString(3, "Revenue");
            ps.setDouble(4, 70000);
            ps.executeUpdate();

            System.out.println("\nInitial Records:");
            displayRecords(con);

            // Delete 2 Records
            String deleteSQL = "DELETE FROM governmentEmployee WHERE governmentEmployeeNumber=?";
            PreparedStatement deleteStmt = con.prepareStatement(deleteSQL);

            deleteStmt.setInt(1, 202);
            deleteStmt.executeUpdate();

            deleteStmt.setInt(1, 204);
            deleteStmt.executeUpdate();

            System.out.println("\nAfter Deletion:");
            displayRecords(con);

            // Insert New Record
            ps.setInt(1, 205);
            ps.setString(2, "Sumiya");
            ps.setString(3, "Finance");
            ps.setDouble(4, 85000);
            ps.executeUpdate();

            System.out.println("\nAfter New Insertion:");
            displayRecords(con);

            // Update Record
            String updateSQL = "UPDATE governmentEmployee SET service=?, funds=? WHERE governmentEmployeeNumber=?";
            PreparedStatement updateStmt = con.prepareStatement(updateSQL);

            updateStmt.setString(1, "Administration");
            updateStmt.setDouble(2, 95000);
            updateStmt.setInt(3, 205);
            updateStmt.executeUpdate();

            System.out.println("\nFinal Records:");
            displayRecords(con);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Records Method
    public static void displayRecords(Connection con) throws SQLException {

        PreparedStatement ps = con.prepareStatement("SELECT * FROM governmentEmployee");
        ResultSet rs = ps.executeQuery();

        System.out.println("EmpNo\tName\t\tService\t\tFunds");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("governmentEmployeeNumber") + "\t"
                    + rs.getString("governmentEmployeeName") + "\t"
                    + rs.getString("service") + "\t\t"
                    + rs.getDouble("funds"));
        }
    }
}
