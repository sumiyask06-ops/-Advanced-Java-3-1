import java.sql.*;

public class GE {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/government_db";
        String user = "root";
        String password = "root123";   // Change if your password is different

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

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

            ps.setInt(1,101);
            ps.setString(2,"Rahul Sharma");
            ps.setString(3,"Police");
            ps.setDouble(4,50000);
            ps.executeUpdate();

            ps.setInt(1,102);
            ps.setString(2,"Anita Reddy");
            ps.setString(3,"Health");
            ps.setDouble(4,62000);
            ps.executeUpdate();

            ps.setInt(1,103);
            ps.setString(2,"Ramesh Kumar");
            ps.setString(3,"Education");
            ps.setDouble(4,45000);
            ps.executeUpdate();

            ps.setInt(1,104);
            ps.setString(2,"Priya Singh");
            ps.setString(3,"Revenue");
            ps.setDouble(4,70000);
            ps.executeUpdate();

            System.out.println("\nInitial Records:");
            displayRecords(con);

            // Delete Records
            String deleteSQL = "DELETE FROM governmentEmployee WHERE governmentEmployeeNumber=?";
            PreparedStatement deleteStmt = con.prepareStatement(deleteSQL);

            deleteStmt.setInt(1,102);
            deleteStmt.executeUpdate();

            deleteStmt.setInt(1,104);
            deleteStmt.executeUpdate();

            System.out.println("\nAfter Deletion:");
            displayRecords(con);

            // Insert New Record
            ps.setInt(1,105);
            ps.setString(2,"Suresh Naidu");
            ps.setString(3,"Agriculture");
            ps.setDouble(4,80000);
            ps.executeUpdate();

            System.out.println("\nAfter New Insertion:");
            displayRecords(con);

            // Update Record
            String updateSQL = "UPDATE governmentEmployee SET service=?, funds=? WHERE governmentEmployeeNumber=?";
            PreparedStatement updateStmt = con.prepareStatement(updateSQL);

            updateStmt.setString(1,"Finance");
            updateStmt.setDouble(2,90000);
            updateStmt.setInt(3,105);
            updateStmt.executeUpdate();

            System.out.println("\nFinal Records:");
            displayRecords(con);

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void displayRecords(Connection con) throws SQLException {

        PreparedStatement ps = con.prepareStatement("SELECT * FROM governmentEmployee");
        ResultSet rs = ps.executeQuery();

        System.out.println("EmpNo\tName\t\t\tService\t\tFunds");

        while(rs.next()) {
            System.out.println(
                    rs.getInt("governmentEmployeeNumber") + "\t"
                    + rs.getString("governmentEmployeeName") + "\t"
                    + rs.getString("service") + "\t\t"
                    + rs.getDouble("funds"));
        }
    }
}
