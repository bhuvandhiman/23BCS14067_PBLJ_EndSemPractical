import java.sql.*;
import java.util.*;

public class EmployeeJDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "root";
        String pass = "Bhuvan@10";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO employees VALUES (?, ?, ?)"
            );
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setDouble(3, salary);

            pst.executeUpdate();
            System.out.println("Employee Inserted!\n");

            ResultSet rs = con.createStatement().executeQuery(
                "SELECT * FROM employees"
            );

            System.out.println("ID\tName\tSalary");
            System.out.println("--------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + "\t" +
                    rs.getString(2) + "\t" +
                    rs.getDouble(3)
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
