import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "Dibya@1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {

                System.out.println("\nSTUDENT CRUD MENU ");
                System.out.println("1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();















                switch (choice) {

                    case 1:
                        insertStudent(con, sc);
                        break;

                    case 2:
                        displayStudents(con);
                        break;

                    case 3:
                        updateStudent(con, sc);
                        break;

                    case 4:
                        deleteStudent(con, sc);
                        break;

                    case 5:
                        con.close();
                        sc.close();
                        System.out.println("Program Closed.");


                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }













    static void insertStudent(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, course);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student Inserted Successfully.");
    }













    static void displayStudents(Connection con) throws SQLException {

        String sql = "SELECT * FROM student";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("\nID\tNAME\tAGE\tCOURSE");

        while (rs.next()) {

            System.out.println(
                    rs.getInt("id") + "\t" +
                            rs.getString("name") + "\t" +
                            rs.getInt("age") + "\t" +
                            rs.getString("course"));
        }
    }














    static void updateStudent(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Student ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Course: ");
        String course = sc.nextLine();

        String sql = "UPDATE student SET name=?, age=?, course=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, course);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student Updated Successfully.");
        else
            System.out.println("Student Not Found.");
    }



















    static void deleteStudent(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM student WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student Deleted Successfully.");
        else
            System.out.println("Student Not Found.");
    }
}