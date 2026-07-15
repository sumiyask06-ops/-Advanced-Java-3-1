import java.sql.*;
import java.util.Scanner;

public class Student {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "student",
                    "Student@123");

            Statement st = con.createStatement();

            while (true) {

                System.out.println("\n===== JDBC MENU =====");
                System.out.println("1. Create Table");
                System.out.println("2. Insert Record");
                System.out.println("3. Display Records");
                System.out.println("4. Update Record");
                System.out.println("5. Delete Record");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        st.executeUpdate(
                                "CREATE TABLE IF NOT EXISTS Student(" +
                                "id INT PRIMARY KEY," +
                                "name VARCHAR(50)," +
                                "marks INT)");

                        System.out.println("Table Created Successfully");
                        break;

                    case 2:

    System.out.print("Enter ID: ");
    int id = sc.nextInt();

    ResultSet check = st.executeQuery(
            "SELECT * FROM Student WHERE id=" + id);

    if (check.next()) {
        System.out.println("Student ID already exists!");
        break;
    }

    sc.nextLine();

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Marks: ");
    int marks = sc.nextInt();

    st.executeUpdate(
            "INSERT INTO Student VALUES(" +
            id + ",'" + name + "'," + marks + ")");

    System.out.println("Record Inserted Successfully");
    break;

                    case 3:

                        ResultSet rs = st.executeQuery("SELECT * FROM Student");

                        System.out.println("\nID\tNAME\tMARKS");

                        boolean found = false;

                        while (rs.next()) {

                            found = true;

                            System.out.println(
                                    rs.getInt("id") + "\t" +
                                    rs.getString("name") + "\t" +
                                    rs.getInt("marks"));
                        }

                        if (!found) {
                            System.out.println("No Records Found.");
                        }

                        break;

                    case 4:

                        System.out.print("Enter Student ID: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        st.executeUpdate(
                                "UPDATE Student SET marks=" +
                                newMarks + " WHERE id=" + uid);

                        System.out.println("Record Updated Successfully");
                        break;

                    case 5:

                        System.out.print("Enter Student ID: ");
                        int did = sc.nextInt();

                        st.executeUpdate(
                                "DELETE FROM Student WHERE id=" + did);

                        System.out.println("Record Deleted Successfully");
                        break;

                    case 6:

                        System.out.println("Thank You!");

                        con.close();
                        sc.close();
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
        
