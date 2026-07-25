import java.sql.*;

public class StudentPreparedStmtApp {

    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "student";
    static final String PASSWORD = "student123";

    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            // Create Table
            Statement st = con.createStatement();
            String createTable = "CREATE TABLE IF NOT EXISTS Student (" +
                    "RollNo INT PRIMARY KEY," +
                    "Name VARCHAR(50)," +
                    "Address VARCHAR(100))";
            st.executeUpdate(createTable);
            System.out.println("Student table created successfully.");

            // Insert Initial Records
            st.executeUpdate("INSERT IGNORE INTO Student VALUES(1,'Ravi','Hyderabad')");
            st.executeUpdate("INSERT IGNORE INTO Student VALUES(2,'Sita','Chennai')");
            st.executeUpdate("INSERT IGNORE INTO Student VALUES(3,'Kiran','Bangalore')");

            System.out.println("\nInitial Records:");
            displayRecords(con);

            // Insert Two Records
            String insert = "INSERT INTO Student VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(insert);

            ps.setInt(1, 4);
            ps.setString(2, "meena");
            ps.setString(3, "Pune");
            ps.executeUpdate();

            ps.setInt(1, 5);
            ps.setString(2, "Ramesh");
            ps.setString(3, "Mumbai");
            ps.executeUpdate();

            System.out.println("\nTwo Records Inserted.");

            // Update One Record
            String update = "UPDATE Student SET Address=? WHERE RollNo=?";
            PreparedStatement ups = con.prepareStatement(update);
            ups.setString(1, "Delhi");
            ups.setInt(2, 2);
            ups.executeUpdate();

            System.out.println("One Record Updated.");

            // Delete One Record
            String delete = "DELETE FROM Student WHERE RollNo=?";
            PreparedStatement dps = con.prepareStatement(delete);
            dps.setInt(1, 3);
            dps.executeUpdate();

            System.out.println("One Record Deleted.");

            System.out.println("\nFinal Records:");
            displayRecords(con);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void displayRecords(Connection con) throws SQLException {

        String select = "SELECT * FROM Student";
        PreparedStatement ps = con.prepareStatement(select);
        ResultSet rs = ps.executeQuery();

        System.out.println("--------------------------------------");
        System.out.println("RollNo\tName\tAddress");
        System.out.println("--------------------------------------");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("RollNo") + "\t" +
                    rs.getString("Name") + "\t" +
                    rs.getString("Address"));
        }

        System.out.println("--------------------------------------");

        rs.close();
        ps.close();
    }
}
