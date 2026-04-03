import java.sql.*;

public class Github {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/TEST";
        String username = "root";
        String password = "root";

        Connection con = null;
        PreparedStatement psInsert = null;
        PreparedStatement psUpdate = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database!");

            String insertQuery = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
            psInsert = con.prepareStatement(insertQuery);

            psInsert.setInt(1, 1);
            psInsert.setString(2, "Alice");
            psInsert.setString(3, "HR");
            psInsert.setInt(4, 30000);
            psInsert.executeUpdate();

            psInsert.setInt(1, 2);
            psInsert.setString(2, "Bob");
            psInsert.setString(3, "IT");
            psInsert.setInt(4, 40000);
            psInsert.executeUpdate();

            System.out.println("Records inserted!");

            String updateQuery = "UPDATE employee SET salary = ? WHERE id = ?";
            psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setInt(1, 45000);
            psUpdate.setInt(2, 2);
            psUpdate.executeUpdate();

            System.out.println("Record updated!");

            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM employee");

            System.out.println("\nEmployee Records:");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                ", Name: " + rs.getString("name") +
                                ", Dept: " + rs.getString("department") +
                                ", Salary: " + rs.getInt("salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (psInsert != null) psInsert.close();
                if (psUpdate != null) psUpdate.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}